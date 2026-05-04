<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>


	<div class="container">
	<div class="row">
	<div class="col-5 mx-auto p-5 mt-3 card">
	 ${msg }
	<form action="Teble" method="post"> 
	<input type= "text" name ="name" placeholder="Enter name">
	<input type="text" name="email" placeholder="Enter Email">
	<input type="number" name="phone" placeholder="Enter Phone">
	<input type="Submit">  
	
	
	</form>
	</div>
	</div>
	</div>
	
</body>
</html>