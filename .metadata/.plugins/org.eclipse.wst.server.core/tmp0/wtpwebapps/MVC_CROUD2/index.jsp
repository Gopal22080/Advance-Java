<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Registration</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
    body {
        background: linear-gradient(135deg, #667eea, #764ba2);
        height: 100vh;
    }
    .card {
        border-radius: 15px;
    }
    .form-control {
        border-radius: 10px;
    }
    .btn {
        border-radius: 10px;
    }
</style>

</head>
<body>

<div class="container d-flex align-items-center justify-content-center" style="height:100vh;">
    <div class="col-md-5">

        <div class="card shadow-lg p-4">

            <h2 class="text-center mb-2">🎓 Student Registration</h2>
            <p class="text-center text-muted">Fill details to register</p>
            <hr>

            <!-- Message -->
            <%
                String msg = (String) request.getAttribute("msg");
                if(msg != null){
            %>
                <div class="alert alert-success text-center fw-bold">
                    <%=msg%>
                </div>
            <%
                }
            %>

            <form action="index" method="post">

                <!-- Name -->
                <div class="mb-3">
                    <label class="form-label">Full Name</label>
                    <input type="text" name="name" class="form-control" placeholder="Enter your name" required>
                </div>

                <!-- Email -->
                <div class="mb-3">
                    <label class="form-label">Email Address</label>
                    <input type="email" name="email" class="form-control" placeholder="Enter your email" required>
                </div>

                <!-- Phone -->
                <div class="mb-3">
                    <label class="form-label">Phone Number</label>
                    <input type="text" name="phone" class="form-control" placeholder="Enter 10 digit number"
                           pattern="[0-9]{10}" required>
                </div>

                <!-- Buttons -->
                <div class="d-grid gap-2 mt-3">
                    <button type="submit" class="btn btn-success fw-bold">Register</button>
                    <button type="reset" class="btn btn-outline-secondary">Reset</button>
                </div>

                <!-- Navigation -->
                <div class="text-center mt-3">
                    <a href="display" class="btn btn-warning w-100">View Students</a>
                </div>

            </form>

        </div>

    </div>
</div>

</body>
</html>