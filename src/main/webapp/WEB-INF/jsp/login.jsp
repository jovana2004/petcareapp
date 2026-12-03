<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Prijava</title>
</head>
<body>
	<h1>Prijava korisnika</h1>
	<form action="${pageContext.request.contextPath }/login" method="post">
		<table>
			<tr>
				<td>Korisnicko ime</td>
				<td><input type="text" name="korisnickoIme" required></td>
			</tr>
			<tr>
				<td>Lozinka</td>
				<td><input type="password" name="lozinka" required></td>
			</tr>
			<tr>
				<td colspan="2">
					<button type="submit">Prijavi se</button>
				</td>
			</tr>
		</table>
	</form>
	<p style="color: red;">${greska }</p>
	<br>
	<a href="${pageContext.request.contextPath }/">Pocetna</a>
</body>
</html>