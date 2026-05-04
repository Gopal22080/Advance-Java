<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Details</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
    body{
        background: linear-gradient(135deg, #667eea, #764ba2);
        min-height: 100vh;
    }
    .card{
        border-radius: 20px;
        box-shadow: 0 10px 25px rgba(0,0,0,0.3);
    }
</style>
</head>
<body>

<div class="container d-flex justify-content-center align-items-center" style="min-height:100vh;">

    <div class="col-md-5">
        <div class="card p-4">

            <h3 class="text-center mb-4">📋 Registration Details</h3>

            <table class="table table-bordered">
                <tr>
                    <th>Name</th>
                    <td>${name}</td>
                </tr>
                <tr>
                    <th>Email</th>
                    <td>${email}</td>
                </tr>
                <tr>
                    <th>CGPA</th>
                    <td>${cgpa}</td>
                </tr>
                <tr>
                    <th>Age</th>
                    <td>${age}</td>
                </tr>
            </table>

            <div class="text-center mt-3">
                <a href="form.jsp" class="btn btn-primary">⬅ Back to Form</a>
            </div>

        </div>
    </div>

</div>

</body>
</html>
