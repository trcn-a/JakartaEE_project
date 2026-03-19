package com.example.jakartaeelab2.controller;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet that displays a member profile page.
 * Retrieves a member ID from request parameters and generates
 * an HTML page with member information such as name, role, and group.
 */
@WebServlet("/member")
public class MemberServlet extends HttpServlet {

    /**
     * Handles GET requests and returns an HTML page with member details.
     *
     * @param request  HTTP request containing "id" parameter
     * @param response HTTP response with generated HTML content
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

        response.setContentType("text/html;charset=UTF-8");

        // Отримуємо параметр id з URL
        String memberId = request.getParameter("id");

        // Змінні для збереження даних про учасника
        String name = "Невідомий учасник";
        String role = "Немає даних";
        String group = "Немає групи";

        // логіка вибору залежно від ID
        if ("1".equals(memberId)) {
            name = "Танасієнко Анастасія";
            role = "Backend Розробник (Java)";
            group = "ІА-51мп";
        } else if ("2".equals(memberId)) {
            name = "Турчин Аліна";
            role = "Backend Розробник (Java)";
            group = "ІА-51мп";
        } else if ("3".equals(memberId)) {
            name = "Олещук Ольга";
            role = "Backend Розробник (Java)";
            group = "ІА-52мп";
        } else if ("4".equals(memberId)) {
            name = "Засінець Андрій";
            role = "Backend Розробник (Java)";
            group = "ІА-52мп";
        }

        // HTML-відповідь
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html lang='uk'>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<title>Профіль учасника: " + name + "</title>");

            out.println("<link rel='stylesheet' href='css/style.css'>");
            out.println("</head>");
            out.println("<body>");

            out.println("<div class='container'>");

            out.println("<h1>Особиста сторінка учасника</h1>");
            out.println("<h2>Ім'я: " + name + "</h2>");
            out.println("<p><strong>Номер групи:</strong> " + group + "</p>");
            out.println("<p><strong>Роль у проєкті:</strong> " + role + "</p>");

            out.println("<hr style='border: 0; border-top: 1px solid #E5E5EA; margin: 30px 0;'>");
            out.println("<p style='color: var(--text-muted);'>Java Servlet</p>");
            out.println("<br>");

            // посилання назад у вигляді кнопки
            out.println("<a href='index.html' class='btn'>← Повернутися на головну</a>");

            out.println("</div>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}