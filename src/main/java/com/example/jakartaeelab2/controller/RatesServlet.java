package com.example.jakartaeelab2.controller;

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
 * Servlet for displaying exchange rates page.
 * Handles GET requests, retrieves today's rates from storage,
 * and forwards data to a JSP view for rendering.
 */
@WebServlet("/rates")
public class RatesServlet extends HttpServlet {

    /**
     * Processes GET requests and prepares data for the rates page.
     *
     * @param req  HTTP request
     * @param resp HTTP response
     * @throws ServletException if forwarding fails
     * @throws IOException      if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        LocalDate today = LocalDate.now();
        req.setAttribute("currentDate", today);

        List<Rate> todayRates = InMemoryStorage.getRatesForDate(today);
        req.setAttribute("todayRates", todayRates);

        req.getRequestDispatcher("rates.jsp").forward(req, resp);
    }
}