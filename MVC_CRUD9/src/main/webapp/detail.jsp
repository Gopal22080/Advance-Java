<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
</head>
<body>
		<div class="container">
		<div class="row">
		<div class="col-5 mx-auto mt-3 p-5 card">
		<h1>Registration Form</h1>

 ${msg }
	<form action="detail" method="post">
		
		<input type="text" name="name" placeholder="Enter name" class="form-control" >
		<br>
		<input type="text" name ="email" placeholder="Enter Email" class="form-control">
		<br>
		<input type="text" name = "phone" placeholder="Enter your Phone No." class="form-control">
		<br>
<input type ="Submit" class="primary">	
<input type="reset" class="success">
<a href="display" class="btn btn-warning">Display</a>


	</form>
	</div>
		</div>
			</div>
</body>
</html>