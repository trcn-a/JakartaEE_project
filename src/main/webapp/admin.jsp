<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <title>Адмін-панель</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">

    <div class="top-nav">
        <a href="index.html">← На головну</a> |
        <a href="rates">Курси на сьогодні</a> |
        <a href="history">Історія курсу</a> |
        <a href="admin"><strong>Адмін-панель</strong></a>
    </div>

    <h1>Панель адміністратора</h1>

    <c:if test="${not empty sessionScope.successMessage}">
        <p style="color: green; margin-bottom: 15px;">
            <c:out value="${sessionScope.successMessage}" />
        </p>
        <c:remove var="successMessage" scope="session" />
    </c:if>

    <c:if test="${not empty sessionScope.errorMessage}">
        <p style="color: red; margin-bottom: 15px;">
            <c:out value="${sessionScope.errorMessage}" />
        </p>
        <c:remove var="errorMessage" scope="session" />
    </c:if>

    <div class="admin-panel">
        <h3>Операції з валютами та курсами</h3>

        <h4>Додати валюту</h4>
        <form action="admin" method="post" class="admin-form">
            <input type="hidden" name="action" value="addCurrency">

            <input type="text" name="code" placeholder="Код (USD)" required>
            <input type="text" name="name" placeholder="Назва валюти" required>

            <button type="submit" class="btn">Додати валюту</button>
        </form>

        <h4 style="margin-top: 20px;">Редагувати назву валюти</h4>
        <form action="admin" method="post" class="admin-form">
            <input type="hidden" name="action" value="editCurrency">

            <select name="code" required>
                <option value="">Оберіть валюту</option>
                <c:forEach var="c" items="${currencies}">
                    <option value="${c.code}">
                        <c:out value="${c.code}" /> — <c:out value="${c.name}" />
                    </option>
                </c:forEach>
            </select>

            <input type="text" name="newName" placeholder="Нова назва валюти" required>

            <button type="submit" class="btn">Оновити назву</button>
        </form>

        <h4 style="margin-top: 20px;">Ввести або оновити курс на дату</h4>
        <form action="admin" method="post" class="admin-form">
            <input type="hidden" name="action" value="setRate">

            <select name="code" required>
                <option value="">Оберіть валюту</option>
                <c:forEach var="c" items="${currencies}">
                    <option value="${c.code}">
                        <c:out value="${c.code}" /> — <c:out value="${c.name}" />
                    </option>
                </c:forEach>
            </select>

            <input type="date" name="date" required>
            <input type="number" name="value" step="0.01" placeholder="Курс" required>

            <button type="submit" class="btn">Зберегти курс</button>
        </form>

        <h4 style="margin-top: 20px;">Видалити валюту</h4>
        <form action="admin" method="post" class="admin-form">
            <input type="hidden" name="action" value="deleteCurrency">

            <select name="code" required>
                <option value="">Оберіть валюту</option>
                <c:forEach var="c" items="${currencies}">
                    <option value="${c.code}">
                        <c:out value="${c.code}" /> — <c:out value="${c.name}" />
                    </option>
                </c:forEach>
            </select>

            <button type="submit" class="btn">Видалити валюту</button>
        </form>
    </div>

    <h2 style="margin-top: 30px;">Список валют</h2>

    <table>
        <tr>
            <th>Код</th>
            <th>Назва валюти</th>
        </tr>

        <c:forEach var="c" items="${currencies}">
            <tr>
                <td><strong><c:out value="${c.code}" /></strong></td>
                <td><c:out value="${c.name}" /></td>
            </tr>
        </c:forEach>
    </table>

    <c:if test="${empty currencies}">
        <p style="text-align: center; color: #86868b; margin-top: 20px;">
            Список валют порожній.
        </p>
    </c:if>

</div>
</body>
</html>