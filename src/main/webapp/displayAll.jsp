<%@ page import="java.util.List"%>
<%@ page import="com.kce.Employees.entity.Employee"%>

<%
List<Employee> list = (List<Employee>) request.getAttribute("employees");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Display All Employees</title>
</head>
<body>

<h2>Employee Details</h2>

<table border="1">

<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Department</th>
    <th>Designation</th>
    <th>Salary</th>
    <th>Edit</th>
    <th>Delete</th>
</tr>

<%
if(list != null){
    for(Employee emp : list){
%>

<tr>

<td><%= emp.getEmpid() %></td>
<td><%= emp.getName() %></td>
<td><%= emp.getDept() %></td>
<td><%= emp.getDesignation() %></td>
<td><%= emp.getSalary() %></td>

<td>

<form action="EmployeeServlet" method="post">

<input type="hidden" name="option" value="Edit">

<input type="hidden" name="id"
value="<%= emp.getEmpid()%>">

<input type="submit" value="Edit">

</form>

</td>

<td>

<form action="EmployeeServlet" method="post">

<input type="hidden" name="option" value="Delete">

<input type="hidden" name="id"
value="<%= emp.getEmpid()%>">

<input type="submit" value="Delete">

</form>

</td>

</tr>

<%
}
}
%>


</table>
<a href="menu.html">Go Back</a>
</body>
</html>