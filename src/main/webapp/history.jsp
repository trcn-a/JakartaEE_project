<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>


<!DOCTYPE html>
<html lang="uk">
<head>
  <meta charset="UTF-8">
  <title>Історія курсу валюти</title>
  <link rel="stylesheet" href="css/style.css">
  <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
</head>
<body>
<div class="container">

  <div class="top-nav">
    <a href="index.html">← На головну</a> |
    <a href="rates">Курси на сьогодні</a> |
    <a href="history"><strong>Історія курсу</strong></a> |
    <a href="admin">Адмін-панель</a>
  </div>

  <h1>Історія курсу валюти</h1>

  <form action="history" method="get" class="admin-form">
    <select name="code" required>
      <option value="">Оберіть валюту</option>
      <c:forEach var="c" items="${currencies}">
        <option value="${c.code}" <c:if test="${selectedCode == c.code}">selected</c:if>>
          <c:out value="${c.code}" /> — <c:out value="${c.name}" />
        </option>
      </c:forEach>
    </select>

    <input type="date" name="from" value="${fromDate}" required>
    <input type="date" name="to" value="${toDate}" required>

    <button type="submit" class="btn">Показати</button>
  </form>

  <c:if test="${not empty searchError}">
    <p style="color: red; margin-top: 15px;">
      <c:out value="${searchError}" />
    </p>
  </c:if>

  <c:if test="${historyRates != null and empty historyRates}">
    <p style="text-align: center; color: #86868b; margin-top: 20px;">
      За вибраний період дані відсутні.
    </p>
  </c:if>

  <c:if test="${not empty historyRates}">
    <h3 style="margin-top: 20px;">
      Історія курсу <c:out value="${selectedCode}" />
      за період з <c:out value="${fromDate}" /> по <c:out value="${toDate}" />
    </h3>

    <canvas id="rateChart" width="800" height="300"></canvas>


    <table>
      <tr>
        <th>Дата</th>
        <th>Курс</th>
        <th>Тренд</th>
      </tr>

      <c:forEach var="r" items="${historyRates}">
        <tr>
          <td><c:out value="${r.date}" /></td>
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
        </tr>
      </c:forEach>
    </table>


  <script>
    const labels = [
      <c:forEach var="r" items="${historyRates}" varStatus="status">
      "${r.date}"<c:if test="${!status.last}">,</c:if>
      </c:forEach>
    ];

    const values = [
      <c:forEach var="r" items="${historyRates}" varStatus="status">
      ${r.value}<c:if test="${!status.last}">,</c:if>
      </c:forEach>
    ];
    labels.reverse();
    values.reverse();

    const ctx = document.getElementById('rateChart').getContext('2d');

    new Chart(ctx, {
      type: 'line',
      data: {
        labels: labels,
        datasets: [{
          data: values,
          borderWidth: 2,
          fill: false,
          tension: 0.2
        }]
      },
      options: {
        responsive: true,
        plugins: {
          legend: {
            display: false
          }
        },
        scales: {
          y: {
            beginAtZero: false
          }
        }
      }
    });
  </script>

  </c:if>

</div>
</body>
</html>