<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page import="java.util.ArrayList"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
ArrayList<String> friends=new ArrayList();
friends.add("Meghna");
friends.add("Dipali");
friends.add("Sejal");
friends.add("Minal");

request.setAttribute("buddies",friends);
%>

<hr>

<c:forEach var="name" items="${requestScope.buddies }">
<h2>
<c:out value="${name}"></c:out>
</h2>
</c:forEach>

<hr>
</body>
</html>