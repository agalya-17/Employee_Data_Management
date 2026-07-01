<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="com.kce.Employees.entity.Employee"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title> Employee</title>
</head>
<body>

	<%
	Employee emp = (Employee) request.getAttribute("employee");
	%>

	<%
	if (emp != null) {
	%>

	<h2> Employee Details</h2>

	<form action="EmployeeServlet" method="post">

		<input type="hidden" name="option" value="fetchbyid">

		<table border="1">

			<tr>
				<td>Employee ID</td>
				<td><input type="text" name="id" value="<%=emp.getEmpid()%>"
					readonly></td>
			</tr>

			<tr>
				<td>Name</td>
				<td><input type="text" name="name" value="<%=emp.getName()%>">
				</td>
			</tr>

			<tr>
				<td>Department</td>
				<td><input type="text" name="dept" value="<%=emp.getDept()%>">
				</td>
			</tr>

			<tr>
				<td>Designation</td>
				<td><input type="text" name="designation"
					value="<%=emp.getDesignation()%>"></td>
			</tr>

			<tr>
				<td>Salary</td>
				<td><input type="number" name="salary"
					value="<%=emp.getSalary()%>"></td>
			</tr>

		
		</table>

	</form>

	<%
	} else {
	%>

	<h2 align="center">Employee Not Found</h2>


	<%
	}
	%>
		<a href="menu.html">Go Back</a>
	

</body>
</html>