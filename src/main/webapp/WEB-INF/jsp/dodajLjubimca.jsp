<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<title>Dodaj ljubimca</title>
</head>
<body>

<h1>Dodaj ljubimca</h1>

<form action="${pageContext.request.contextPath}/dodajLjubimca" method="post">

Ime: <input type="text" name="ime"><br>
Vrsta: <input type="text" name="vrsta"><br>
Rasa: <input type="text" name="rasa"><br>
Pol: <input type="text" name="pol"><br>
Datum rodjenja: <input type="date" name="datumRodjenja"><br>
Opis: <input type="text" name="opis"><br>

<button type="submit">Sacuvaj</button>

</form>

<br>
<a href="${pageContext.request.contextPath}/profil">Nazad</a>

</body>
</html>