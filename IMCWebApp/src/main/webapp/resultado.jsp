<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Resultado IMC</title>
</head>
<body>
<h2>RESULTADOS</h2>
<p>Índice de Masa Corporal: <strong><%= request.getAttribute("imc") %></strong></p>
<p>Atendiendo al IMC, tiene: <strong><%= request.getAttribute("clasificacion") %></strong></p>

<a href="index.jsp">Volver</a>
</body>
</html>