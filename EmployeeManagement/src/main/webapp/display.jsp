<%@page import="com.model.Employee"%>
<%@page import="java.util.List"%>
<%@page import="com.dao.EmployeeDAOImpl"%>
<%@page import="com.dao.EmlpoyeeDAO"%>
<%@page import="java.util.Iterator"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
	EmployeeDAOImpl dao = new EmployeeDAOImpl();
	List<Employee> employeeList = dao.getAllEmployees();
	%>

	<table>
		<tr>
			<th>ID</th>
			<th>NAME</th>
			<th>SALARY</th>
			<th>DEPT</th>
			<th>DELETE</th>
			<th>UPDATE</th>
		</tr>

		<%
		Iterator<Employee> itr = employeeList.iterator();
		while (itr.hasNext()) {
			Employee employee = itr.next();
		%>

		<tr>
			<td><%=employee.getEmpid()%></td>
			<td><%=employee.getEname()%></td>
			<td><%=employee.getSalary()%></td>
			<td><%=employee.getDept()%></td>
			<td>
				<%
				out.print("<a href='DeleteServlet?id=" + employee.getEmpid() + "'>" + "DELETE" + "</a>");
				%>
			</td>
			<td>
				<%
				out.print("<a href='UpdateFormServlet?id=" + employee.getEmpid() + "'>" + "UPDATE" + "</a>");
				%>
			</td>
		</tr>
		<%
		}
		%>
	</table>
</body>
</html>