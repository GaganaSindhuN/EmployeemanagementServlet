<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 
<%@ page import="java.util.List" %>
<%@ page import="com.employee.Employee" %>
 
<!DOCTYPE html>
<html>
<head>
    <title>Employee List</title>
</head>
<body>
 
<h2>Employee List</h2>
 
<table border="1">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Salary</th>
    </tr>
 
<%
    List<Employee> employees =
        (List<Employee>) request.getAttribute("employees");
 
    if (employees != null) {
        for (Employee e : employees) {
%>
    <tr>
        <td><%= e.getId() %></td>
        <td><%= e.getName() %></td>
        <td><%= e.getSalary() %></td>
    </tr>
<%
        }
    }
%>
 
</table>
 
<br/>
<a href="addEmployee.jsp">Add New Employee</a>
 
</body>
</html>