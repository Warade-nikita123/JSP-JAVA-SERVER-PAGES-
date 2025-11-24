<%@page import="com.model.Vehicle"%>
<%@page import="java.util.List"%>
<%@page import="com.dao.VehicleDAOImpl"%>
<%@page import="com.dao.VehicleDAO"%>
<%@page import="java.util.Iterator"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Vehicle Details</title>
<link rel="stylesheet" href="css/table.css">
</head>
<body>
<%
VehicleDAO dao=new VehicleDAOImpl();
List<Vehicle> vehicleList=dao.getAllVehicles();
%>

<table>
		<tr>
			<th>VEHICLE_ID</th>
			<th>MODEL</th>
			<th>BRAND</th>
			<th>PRICE</th>
			<th>DELETE</th>
			<th>UPDATE</th>
		</tr>

		<%
		Iterator<Vehicle> itr = vehicleList.iterator();
		while (itr.hasNext()) {
			Vehicle vehicle = itr.next();
		%>

		<tr>
			<td><%=vehicle.getVehicle_id() %></td>
			<td><%=vehicle.getModel()%></td>
			<td><%=vehicle.getBrand() %></td>
			<td><%=vehicle.getPrice() %></td>
			<td>
				<%
				out.print("<a href='DeleteServlet?id=" + vehicle.getVehicle_id() + "'>" + "DELETE" + "</a>");
				%>
			</td>
			<td>
				<%
				out.print("<a href='update.jsp?id=" + vehicle.getVehicle_id() + "'>" + "UPDATE" + "</a>");
				%>
			</td>
		</tr>
		<%
		}
		%>
	</table>

</body>
</html>