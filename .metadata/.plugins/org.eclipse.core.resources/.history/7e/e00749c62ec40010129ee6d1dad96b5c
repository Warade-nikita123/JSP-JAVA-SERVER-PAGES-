<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@page import="com.model.Vehicle"%>
<%@page import="com.dao.VehicleDAOImpl"%>
<%@page import="com.dao.VehicleDAO"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="css/form.css">
</head>
<body>
<%
int id=Integer.parseInt(request.getParameter("id"));
VehicleDAO dao=new VehicleDAOImpl();
Vehicle vehicle=dao.findVehicleById(id);
request.setAttribute("vehicle",vehicle);
%>

<h1>VEHICLE UPADTE FORM</h1>

<form action="UpdateServlet" method="get">
VEHICLE_ID : <input type="text" name="id" value="${requestScope.vehicle.vehicle_id }"> <br>
MODEL : <input type="text" name="model" value="${requestScope.vehicle.model }"> <br>
BRAND : <input type="text" name="brand" value="${requestScope.vehicle.brand }"> <br>
PRICE:<input type="text" name="price" value="${requestScope.vehicle.price }"> <br>
<input type="submit" value="UPDATE">
</form>



</body>
</html>