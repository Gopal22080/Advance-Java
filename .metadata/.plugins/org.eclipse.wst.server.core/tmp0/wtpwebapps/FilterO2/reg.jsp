<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<form action="reg">
	
	<input type ="text" name ="name" placeholder="Enter Name"
	value ="<%=request.getParameter("name")!=null?request.getParameter("name"):"" %>"
	>
	<br>
	<span>${nameErr }</span>
	<br>

	<input type="text" name ="email" placeholder="Enter Email"
	value="<%=request.getParameter("name")!=null?request.getParameter("name"):"" %>"
	>
	<br>
	<span>${emailErr }</span>
	
	<input type="text" name="phone" placeholder="Enter Phone No."
	value="<%=request.getParameter("name")!=null?request.getParameter("name"):"" %>"
	>
	<br>
	<span>${phoneErr }</span>
	
	<input type="submit"> 
	
	
	</form>

</body>
</html>