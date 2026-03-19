package com.example.jakartaeelab2.controller;

import com.example.jakartaeelab2.model.Currency;
import com.example.jakartaeelab2.model.Rate;
import com.example.jakartaeelab2.repository.InMemoryStorage;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;


/**
 * Servlet for displaying exchange rate history.
 * Handles GET requests, processes filter parameters (currency code and date range),
 * and forwards data to a JSP view.
 * </p>
 */
@WebServlet("/history")
public class HistoryServlet extends HttpServlet {


    /**
     * Processes GET requests and prepares data for the history page.
     *
     * @param req  HTTP request containing filter parameters
     * @param resp HTTP response
     * @throws ServletException if forwarding fails
     * @throws IOException      if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        List<Currency> currencies = InMemoryStorage.getCurrencies();
        req.setAttribute("currencies", currencies);

        String code = req.getParameter("code");
        String from = req.getParameter("from");
        String to = req.getParameter("to");

        req.setAttribute("selectedCode", code);

        if (code != null && !code.isBlank()) {
            try {
                LocalDate fromDate;
                LocalDate toDate;

                if ((from == null || from.isBlank()) && (to == null || to.isBlank())) {
                    toDate = LocalDate.now();
                    fromDate = toDate.minusDays(7);
                } else {
                    fromDate = LocalDate.parse(from);
                    toDate = LocalDate.parse(to);
                }

                req.setAttribute("fromDate", fromDate);
                req.setAttribute("toDate", toDate);

                if (fromDate.isAfter(toDate)) {
                    req.setAttribute("searchError", "Дата початку не може бути пізніше дати завершення.");
                } else {
                    List<Rate> historyRates = InMemoryStorage.findRates(
                            code,
                            fromDate,
                            toDate,
                            0,
                            Integer.MAX_VALUE
                    );

                    req.setAttribute("historyRates", historyRates);
                }
            } catch (Exception e) {
                req.setAttribute("searchError", "Некоректно введені дані для пошуку.");
            }
        }

        req.getRequestDispatcher("history.jsp").forward(req, resp);
    }
}