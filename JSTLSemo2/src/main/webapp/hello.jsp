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
<c:set var="num" value="${65}"></c:set>

<c:if test ="${num>50}">
<h1>
<c:out value="${'NO IS GREATER' }"></c:out>
</h1>
</c:if>

<hr>

<c:choose>

<c:when test="${num>69 }">
<h1>
<c:out value="${'NO IS GREATER'}"></c:out>
</h1>
</c:when>

<c:otherwise>
<h1>
<c:out value="${'NO IS NOT GREATER'}"></c:out>
</h1>
</c:otherwise>

</c:choose>

<hr>

<c:forEach var="x" begin="1" end="10">
<h1>
<c:out value="${x}"></c:out>
</h1>
</c:forEach>

<hr>

<c:forEach var="i" begin="2" end="10" step="2">
<h1>
<c:out value="${i}"></c:out>
</h1>
</c:forEach>

</body>
</html>