<%@ page import="java.util.List"%>
<%@ page import="com.kce.Employees.entity.Employee"%>

<%
List<Employee> list = (List<Employee>) request.getAttribute("employees");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Search Employee</title>
</head>
<body>

<h2>Select Employee ID</h2>

<form action="EmployeeServlet" method="post">

    <select name="id">

        <% if(list != null){ 
              for(Employee emp : list){ %>

        <option value="<%=emp.getEmpid()%>">
            <%=emp.getEmpid()%>
        </option>

        <%   }
           } %>

    </select>

    <br><br>

    <input type="submit" name="option" value="fetchbyId">

</form>

</body>
</html>