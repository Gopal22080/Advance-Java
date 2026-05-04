<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Student</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
    body {
        background: linear-gradient(135deg, #43cea2, #185a9d);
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

            <h2 class="text-center mb-2">✏️ Update Student</h2>
            <p class="text-center text-muted">Modify student details</p>
            <hr>

            <!-- Message -->
            <c:if test="${not empty msg}">
                <div class="alert alert-success text-center fw-bold">
                    ${msg}
                </div>
            </c:if>

            <form action="edit" method="post">

                <!-- Hidden ID -->
                <input type="hidden" name="id" value="${student.id}">

                <!-- Name -->
                <div class="mb-3">
                    <label class="form-label">Full Name</label>
                    <input type="text" name="name" class="form-control"
                           value="${student.name}" required>
                </div>

                <!-- Email -->
                <div class="mb-3">
                    <label class="form-label">Email Address</label>
                    <input type="email" name="email" class="form-control"
                           value="${student.email}" required>
                </div>

                <!-- Phone -->
                <div class="mb-3">
                    <label class="form-label">Phone Number</label>
                    <input type="text" name="phone" class="form-control"
                           value="${student.phone}" pattern="[0-9]{10}" required>
                </div>

                <!-- Buttons -->
                <div class="d-grid gap-2 mt-3">
                    <button type="submit" class="btn btn-success fw-bold">Update</button>
                    <button type="reset" class="btn btn-outline-secondary">Reset</button>
                </div>

                <!-- Navigation -->
                <div class="text-center mt-3">
                    <a href="display" class="btn btn-warning w-100">Back to List</a>
                </div>

            </form>

        </div>

    </div>
</div>

</body>
</html>