<%@ page import="com.kce.Employees.entity.Employee"%>

<%
Employee emp=(Employee)request.getAttribute("employee");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Employee</title>
</head>
<body>

<form action="EmployeeServlet" method="post">

<input type="hidden" name="option" value="Update">

<table border="1">

<tr>
<td>ID</td>

<td>

<input type="text"
name="id"
value="<%= emp.getEmpid()%>"
readonly>

</td>

</tr>

<tr>

<td>Name</td>

<td>

<input type="text"
name="name"
value="<%= emp.getName()%>">

</td>

</tr>

<tr>

<td>Department</td>

<td>

<input type="text"
name="dept"
value="<%= emp.getDept()%>">

</td>

</tr>

<tr>

<td>Designation</td>

<td>

<input type="text"
name="designation"
value="<%= emp.getDesignation()%>">

</td>

</tr>

<tr>

<td>Salary</td>

<td>

<input type="text"
name="salary"
value="<%= emp.getSalary()%>">

</td>

</tr>

<tr>

<td colspan="2">

<input type="submit"
value="Update">

</td>

</tr>

</table>

</form>

		<a href="menu.html">Go Back</a>


</body>
</html>