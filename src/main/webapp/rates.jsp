<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="uk">
<head>
    <title>Курси валют</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">

    <div class="top-nav">
        <a href="index.html">← На головну</a> |
        <a href="rates">👤 Увійти як Гість</a> |
        <a href="rates?admin=true">⚙️ Увійти як Адмін</a>
    </div>

    <h1>Курси валют на <c:out value="${currentDate}" /></h1>

    <!-- ADMIN PANEL -->
    <c:if test="${isAdmin}">
        <div class="admin-panel">
            <h3>Панель адміністратора</h3>

            <!-- 1) Додати валюту -->
            <h4>Додати валюту</h4>
            <form action="rates" method="post" class="admin-form">
                <input type="hidden" name="admin" value="true">
                <input type="hidden" name="action" value="addCurrency">

                <input type="text" name="code" placeholder="Код (PLN)" required>
                <input type="text" name="name" placeholder="Назва валюти" required>
                <button type="submit" class="btn">Додати валюту</button>
            </form>

            <!-- 2) Ввести/оновити курс на дату -->
            <h4 style="margin-top: 16px;">Ввести курс на дату</h4>
            <form action="rates" method="post" class="admin-form">
                <input type="hidden" name="admin" value="true">
                <input type="hidden" name="action" value="setRate">

                <select name="code" required>
                    <c:forEach var="c" items="${currencies}">
                        <option value="${c.code}">
                            <c:out value="${c.code}" /> — <c:out value="${c.name}" />
                        </option>
                    </c:forEach>
                </select>

                <input type="date" name="date" required>
                <input type="number" step="0.01" name="value" placeholder="Курс" required>

                <button type="submit" class="btn">Зберегти курс</button>
            </form>

            <!-- 3) Видалити валюту -->
            <h4 style="margin-top: 16px;">Видалити валюту</h4>
            <form action="rates" method="post" class="admin-form">
                <input type="hidden" name="admin" value="true">
                <input type="hidden" name="action" value="deleteCurrency">

                <select name="code" required>
                    <c:forEach var="c" items="${currencies}">
                        <option value="${c.code}">
                            <c:out value="${c.code}" /> — <c:out value="${c.name}" />
                        </option>
                    </c:forEach>
                </select>

                <button type="submit" class="btn">Видалити</button>
            </form>
        </div>
    </c:if>

    <!-- TABLE: TODAY RATES -->
    <table>
        <tr>
            <th>Код</th>
            <th>Назва валюти</th>
            <th>Курс</th>
            <th>Тренд</th>
            <th>Дата</th>
        </tr>

        <c:forEach var="r" items="${todayRates}">
            <tr>
                <td><strong><c:out value="${r.currency.code}" /></strong></td>
                <td><c:out value="${r.currency.name}" /></td>
                <td><c:out value="${r.value}" /> ₴</td>

                <td>
                    <c:choose>
                        <c:when test="${r.trend == 'UP'}">
                            <span class="up">▲ Зростає</span>
                        </c:when>
                        <c:when test="${r.trend == 'DOWN'}">
                            <span class="down">▼ Падає</span>
                        </c:when>
                        <c:otherwise>
                            <span class="same">▬ Без змін</span>
                        </c:otherwise>
                    </c:choose>
                </td>

                <td><c:out value="${r.date}" /></td>
            </tr>
        </c:forEach>
    </table>

    <c:if test="${empty todayRates}">
        <p style="text-align: center; color: #86868b; margin-top: 20px;">
            Дані про курси відсутні.
        </p>
    </c:if>

</div>
</body>
</html>