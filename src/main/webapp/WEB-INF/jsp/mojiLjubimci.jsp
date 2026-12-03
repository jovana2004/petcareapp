<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
<title>Moji ljubimci</title>
</head>
<body>

<h1>Moji ljubimci</h1>

<a href="${pageContext.request.contextPath}/dodajLjubimca">Dodaj novog</a>

<br><br>

<table border="1">
<tr>
    <th>Ime</th>
    <th>Vrsta</th>
    <th>Rasa</th>
    <th>Pol</th>
    <th>Aktivnosti</th>
</tr>

<c:forEach var="l" items="${ljubimci}">
<tr>
    <td>${l.ime}</td>
    <td>${l.vrsta}</td>
    <td>${l.rasa}</td>
    <td>${l.pol}</td>
    <td>
        <a href="${pageContext.request.contextPath}/aktivnosti/${l.idLjubimac}">Prikazi aktivnosti</a>
    </td>
</tr>
</c:forEach>

</table>

<br>
<a href="${pageContext.request.contextPath}/profil">Nazad</a>

</body>
</html>