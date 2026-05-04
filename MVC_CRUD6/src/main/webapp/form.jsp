<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Form</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
</head>
<body>

 <div class="containar">
 	<div class="row">
 		<div class="col-8 mx-auto mt-5 p-3 card"> 
 ${msg }
<form action="reg" method="post">
<h2>Registation Form</h2>
<input type="text" name="name" placeholder="Enter Name" class="from-control">
<br>
<input type="text" name="age" placeholder="Enter Age" class="from-control">
<br>
<input type="submit" class="btn btn-success">
<input type="reset" class="btn btn-primary">
<a href="display" class= "btn btn-warning">Display</a>
</form>

					</div>
 	 			</div>
 			</div>
</body>
</html>