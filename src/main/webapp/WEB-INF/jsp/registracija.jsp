<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Registracija</title>
</head>
<body>
	<h1>Registracija korisnika</h1>
	<form action="${pageContext.request.contextPath }/registracija"
		method="post">
		<table>
			<tr>
				<td>Ime:</td>
				<td><input type="text" name="ime" required></td>
			</tr>
			<tr>
				<td>Prezime</td>
				<td><input type="text" name="prezime" required></td>
			</tr>
			<tr>
				<td>Email:</td>
				<td><input type="email" name="email" reuqired></td>
			</tr>
			<tr>
				<td>Korisnicko ime:</td>
				<td><input type="text" name="korisnickoIme" required></td>
			</tr>
			<tr>
				<td>Lozinka</td>
				<td><input type="password" name="lozinka" required></td>
			</tr>
			<tr>
				<td colspan="2">
					<button type="submit">Registruj se</button>
				</td>
			</tr>
		</table>
	</form>
	<p style="color: red;">${greska }</p>
	<p style="">${poruka }</p>
	<br>
	<a href="${pageContext.request.contextPath }/"}>Pocetna</a>
</body>
</html>