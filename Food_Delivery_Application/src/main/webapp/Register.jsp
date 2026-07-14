<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Feast Register</title>

<link rel="stylesheet" href="css/Register.css">

</head>

<body>

<div class="register-card">

    <form action="CallingRegisterServlet" method="post">

        <h1>Create Account</h1>

        <input type="text"
               name="username"
               placeholder="Full Name"
               required>

        <input type="email"
               name="email"
               placeholder="Email"
               required>

        <input type="hidden"
               name="role"
               
               value="customer"
               required>

        <input type="text"
               name="address"
               placeholder="Address"
               required>

        <input type="password"
               name="password"
               placeholder="Password"
               required>

        <button type="submit">

            Register

        </button>

        <p>

            Already have an account?

            <a href="Login.jsp">

                Login

            </a>

        </p>

    </form>

</div>

</body>
</html>