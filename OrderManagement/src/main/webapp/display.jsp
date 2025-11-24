<%@page import="com.model.Order" %>
<%@page import="java.util.List" %>
<%@page import="com.dao.OrderDAO" %>
<%@page import="com.dao.OrderDAOImpl" %>
<%@page import="java.util.Iterator" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Orders Record</title>
<link rel="stylesheet" href="css/table.css">
</head>
<body>
<%
OrderDAO dao=new OrderDAOImpl();
List<Order> orderList=dao.getAllOrders();
%>

<table>
<tr>
<th>ID</th>
<th>CUSTOMER_NAME</th>
<th>PRODUCT_NAME</th>
<th>QUANTITY</th>
<th>DELETE</th>
<th>UPDATE</th>
</tr>

<%
Iterator<Order> itr=orderList.iterator();
while(itr.hasNext()){
	Order order=itr.next();
%>

<tr>
<td><%=order.getOrder_id() %></td>
<td><%=order.getCustomer_name() %></td>
<td><%=order.getProduct_name() %></td>
<td><%=order.getQuantity() %></td>
<td>
<%
out.print("<a href='DeleteServlet?oid="+order.getOrder_id()+"'>DELETE</a>");

%>
</td>
<td>
<%
out.print("<a href='UpdateFormServlet?oid="+order.getOrder_id()+"'>UPDATE</a>");
%>
</td>

<%
}
%>

</table>
</body>
</html>