package com.example.jakartaeelab2.controller;

import com.example.jakartaeelab2.model.Currency;
import com.example.jakartaeelab2.model.Rate;
import com.example.jakartaeelab2.repository.InMemoryStorage;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@WebServlet("/admin")
public class AdminServlet extends HttpServlet {

    private Validator validator;

    @Override
    public void init() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Currency> currencies = InMemoryStorage.getCurrencies();
        req.setAttribute("currencies", currencies);

        req.getRequestDispatcher("admin.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");

        try {
            if ("addCurrency".equals(action)) {
                handleAddCurrency(req, resp);
                return;
            }

            if ("editCurrency".equals(action)) {
                handleEditCurrency(req, resp);
                return;
            }

            if ("setRate".equals(action)) {
                handleSetRate(req, resp);
                return;
            }

            if ("deleteCurrency".equals(action)) {
                handleDeleteCurrency(req, resp);
                return;
            }

            setError(req, "Невідома дія.");
        } catch (Exception e) {
            setError(req, "Сталася помилка під час виконання операції.");
        }

        resp.sendRedirect("admin");
    }

    private void handleAddCurrency(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String code = req.getParameter("code");
        String name = req.getParameter("name");

        Currency currency = new Currency(
                0,
                normalizeCode(code),
                normalizeText(name)
        );

        String validationError = getFirstValidationError(currency);
        if (validationError != null) {
            setError(req, validationError);
            resp.sendRedirect("admin");
            return;
        }

        if (InMemoryStorage.existsCurrencyCode(currency.getCode())) {
            setError(req, "Валюта з таким кодом уже існує.");
            resp.sendRedirect("admin");
            return;
        }

        InMemoryStorage.addCurrency(currency.getCode(), currency.getName());
        setSuccess(req, "Валюту успішно додано.");
        resp.sendRedirect("admin");
    }

    private void handleEditCurrency(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String code = req.getParameter("code");
        String newName = req.getParameter("newName");

        Currency existing = InMemoryStorage.getCurrencyByCode(normalizeCode(code));

        if (existing == null) {
            setError(req, "Валюту не знайдено.");
            resp.sendRedirect("admin");
            return;
        }

        Currency updatedCurrency = new Currency(
                existing.getId(),
                existing.getCode(),
                normalizeText(newName)
        );

        String validationError = getFirstValidationError(updatedCurrency);
        if (validationError != null) {
            setError(req, validationError);
            resp.sendRedirect("admin");
            return;
        }

        InMemoryStorage.updateCurrency(
                updatedCurrency.getId(),
                updatedCurrency.getCode(),
                updatedCurrency.getName()
        );

        setSuccess(req, "Назву валюти успішно оновлено.");
        resp.sendRedirect("admin");
    }

    private void handleSetRate(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String code = req.getParameter("code");
        String dateStr = req.getParameter("date");
        String valueStr = req.getParameter("value");

        Currency currency = InMemoryStorage.getCurrencyByCode(normalizeCode(code));

        if (currency == null) {
            setError(req, "Валюту не знайдено.");
            resp.sendRedirect("admin");
            return;
        }

        LocalDate date = null;
        BigDecimal value = null;

        try {
            if (dateStr != null && !dateStr.isBlank()) {
                date = LocalDate.parse(dateStr);
            }
        } catch (Exception e) {
            setError(req, "Некоректна дата.");
            resp.sendRedirect("admin");
            return;
        }

        try {
            if (valueStr != null && !valueStr.isBlank()) {
                value = new BigDecimal(valueStr.trim());
            }
        } catch (Exception e) {
            setError(req, "Некоректне значення курсу.");
            resp.sendRedirect("admin");
            return;
        }

        Rate rate = new Rate();
        rate.setCurrency(currency);
        rate.setDate(date);
        rate.setValue(value);

        String validationError = getFirstValidationError(rate);
        if (validationError != null) {
            setError(req, validationError);
            resp.sendRedirect("admin");
            return;
        }

        boolean saved = InMemoryStorage.addRate(
                currency.getCode(),
                rate.getDate(),
                rate.getValue()
        );

        if (!saved) {
            setError(req, "Не вдалося зберегти курс.");
            resp.sendRedirect("admin");
            return;
        }

        setSuccess(req, "Курс успішно збережено.");
        resp.sendRedirect("admin");
    }

    private void handleDeleteCurrency(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String code = req.getParameter("code");

        if (code == null || code.isBlank()) {
            setError(req, "Оберіть валюту для видалення.");
            resp.sendRedirect("admin");
            return;
        }

        Currency currency = InMemoryStorage.getCurrencyByCode(normalizeCode(code));

        if (currency == null) {
            setError(req, "Валюту не знайдено.");
            resp.sendRedirect("admin");
            return;
        }

        InMemoryStorage.deleteCurrency(currency.getId());
        setSuccess(req, "Валюту успішно видалено.");
        resp.sendRedirect("admin");
    }

    private String getFirstValidationError(Object object) {
        Set<ConstraintViolation<Object>> violations = validator.validate(object);

        if (violations.isEmpty()) {
            return null;
        }

        return violations.iterator().next().getMessage();
    }

    private String normalizeCode(String code) {
        if (code == null) {
            return null;
        }
        return code.trim().toUpperCase();
    }

    private String normalizeText(String text) {
        if (text == null) {
            return null;
        }
        return text.trim();
    }

    private void setSuccess(HttpServletRequest req, String message) {
        req.getSession().setAttribute("successMessage", message);
    }

    private void setError(HttpServletRequest req, String message) {
        req.getSession().setAttribute("errorMessage", message);
    }
}