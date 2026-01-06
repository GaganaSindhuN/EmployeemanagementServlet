<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action ="employee" method ="post">
<input type = "hidden" name ="action" value ="add"/>

Employee ID:<input type ="text" name="id" /> <br><br/>
Name: <input type ="text" name ="name"/> <br><br/>
Salary:<input type = "text" name="salary"/> <br> <br/>

<input type ="submit" value="Add Employee"/>
</form>
</body>
</html>