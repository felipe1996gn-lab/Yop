<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Cálculo IMC</title>
</head>
<body>
<h2>CALCULO DEL IMC</h2>
<form action="ImcServlet" method="post">
    <label>Escribe tu ALTURA actual:</label>
    <input type="text" name="altura" required> cm<br><br>

    <label>Escribe tu PESO actual:</label>
    <input type="text" name="peso" required> kg<br><br>

    <input type="submit" value="Calcular IMC">
</form>
</body>
</html>