<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Dodaj aktivnost</title>
</head>
<body>

<h1>Dodaj aktivnost za ljubimca: ${ljubimac.ime}</h1>

<form action="${pageContext.request.contextPath}/sacuvajAktivnost/${ljubimac.id}" method="post">

    <br>

    Datum aktivnosti:
    <input type="date" name="datumAktivnosti" required>
    <br><br>

    Trajanje (u minutama):
    <input type="number" name="trajanje" required>
    <br><br>

    Obavljeno:
    <select name="obavljeno">
        <option value="true">Da</option>
        <option value="false">Ne</option>
    </select>
    <br><br>

    Opis:
    <input type="text" name="opis">
    <br><br>

    Kategorija:
    <select name="idKategorija" required>
        <option value="">-- Izaberi kategoriju --</option>

        <c:forEach var="k" items="${kategorije}">
            <option value="${k.idKategorija}">
                ${k.naziv}
            </option>
        </c:forEach>
    </select>

    <br><br>

    <button type="submit">Sacuvaj aktivnost</button>

</form>

<br>

<a href="${pageContext.request.contextPath}/mojiLjubimci">Nazad na ljubimce</a>

</body>
</html>