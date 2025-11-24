<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>
<c:out value="${'Nikita' }"></c:out>
</h1>

<hr>

<c:set var="num" value="${5 }"></c:set>
<h1>
NUM IS
<c:out value="${num}"></c:out>
</h1>

<hr>

<c:set var="x" value="${100}" scope="session"></c:set>
<h1>
<c:out value="${sessionScope.x}"></c:out>
</h1>


</body>
</html>