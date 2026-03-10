package com.example.jakartaeelab2.controller;

import com.example.jakartaeelab2.repository.InMemoryStorage;
import com.example.jakartaeelab2.model.Currency;
import com.example.jakartaeelab2.model.Rate;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@WebServlet("/rates")
public class RatesServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        boolean isAdmin = "true".equalsIgnoreCase(req.getParameter("admin"));
        req.setAttribute("isAdmin", isAdmin);

        LocalDate today = LocalDate.now();
        req.setAttribute("currentDate", today);

        // для select в адмінці
        List<Currency> currencies = InMemoryStorage.getCurrencies();
        req.setAttribute("currencies", currencies);

        //  курси на сьогодні
        List<Rate> todayRates = InMemoryStorage.getRatesForDate(today);
        req.setAttribute("todayRates", todayRates);

        req.getRequestDispatcher("rates.jsp").forward(req, resp);
    }


}
