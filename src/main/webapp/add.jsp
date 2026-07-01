<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee Details</title>
</head>
<body>
<form action="EmployeeServlet" method="post">
<h1>Employee Details</h1>
Employee Name:
<input type="text" name="name"><br><br>
Department:
<input type="text"  name="dept"><br><br>
Designation:
<input type="text" name="designation"><br><br>
Salary:
<input type="text" name="salary"><br><br>
<button type="submit" name="option" value="add">Add</button>

		<a href="menu.html">Go Back</a>

</form>                                        
</body>
</html>