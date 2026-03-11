<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <title>Курси валют на сьогодні</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">

    <div class="top-nav">
        <a href="index.html">← На головну</a> |
        <a href="rates"><strong>Курси на сьогодні</strong></a> |
        <a href="history">Історія курсу</a> |
        <a href="admin">Адмін-панель</a>
    </div>

    <h1>Курси валют на <c:out value="${currentDate}" /></h1>

    <table>
        <tr>
            <th>Код</th>
            <th>Назва валюти</th>
            <th>Курс</th>
            <th>Тренд</th>
            <th>Дата</th>
            <th></th>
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
                <td>
                    <a class="history-btn" href="history?code=${r.currency.code}">
                        Динаміка
                    </a>  </td>
            </tr>
        </c:forEach>
    </table>

    <c:if test="${empty todayRates}">
        <p style="text-align: center; color: #86868b; margin-top: 20px;">
            Дані про курси валют на сьогодні відсутні.
        </p>
    </c:if>

</div>
</body>
</html>