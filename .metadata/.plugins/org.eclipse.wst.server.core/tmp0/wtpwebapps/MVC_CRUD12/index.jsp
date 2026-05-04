<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>College Registration Form</title>

<!-- Bootstrap 5 CDN -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

<!-- Google Font -->
<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;500;700&display=swap" rel="stylesheet">

<style>
    body{
        background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
        font-family: 'Poppins', sans-serif;
        min-height: 100vh;
    }
    .glass-card{
        backdrop-filter: blur(10px);
        background: rgba(255,255,255,0.15);
        border-radius: 20px;
        box-shadow: 0 10px 25px rgba(0,0,0,0.2);
    }
    .title-text{
        font-weight: 700;
        letter-spacing: 1px;
    }
</style>

</head>
<body>

<div class="container">
    <div class="row justify-content-center align-items-center" style="min-height:100vh;">

        <div class="col-md-5 p-4 glass-card">

            <h2 class="text-center text-white title-text">🎓 College Registration Form</h2>
            <p class="text-center text-light">Fill your details carefully</p>

            <hr class="text-light">

            <!-- success / error message -->
            <p class="text-center text-warning fs-5">${msg}</p>

            <form action="form" method="post">

                <div class="mb-3">
                    <label class="form-label text-white">Full Name</label>
                    <input type="text" name="name" class="form-control shadow-sm" placeholder="Enter your full name">
                </div>

                <div class="mb-3">
                    <label class="form-label text-white">Email</label>
                    <input type="text" name="email" class="form-control shadow-sm" placeholder="Enter your email">
                </div>

                <div class="mb-3">
                    <label class="form-label text-white">CGPA</label>
                    <input type="text" name="cgpa" class="form-control shadow-sm" placeholder="Enter your CGPA">
                </div>

                <div class="mb-3">
                    <label class="form-label text-white">Age</label>
                    <input type="text" name="age" class="form-control shadow-sm" placeholder="Enter your age">
                </div>

                <div class="d-flex justify-content-between mt-4">
                    <button type="submit" class="btn btn-success px-4">Submit</button>
                    <button type="reset" class="btn btn-outline-light px-4">Reset</button>
                </div>

            </form>
        </div>
    </div>
</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
