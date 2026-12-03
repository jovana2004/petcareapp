<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Profil</title>
</head>
<body>

    <h1>Profil korisnika</h1>

    <p><b>Ime:</b> ${korisnik.ime}</p>
    <p><b>Prezime:</b> ${korisnik.prezime}</p>
    <p><b>Email:</b> ${korisnik.email}</p>
    <p><b>Korisnicko ime:</b> ${korisnik.korisnickoIme}</p>
    <p><b>Uloga:</b> ${korisnik.uloga.naziv}</p>

    <br>
    <a href="${pageContext.request.contextPath}/logout">Odjava</a>
    <br><br>
    <a href="${pageContext.request.contextPath}/">Pocetna</a>

</body>
</html>