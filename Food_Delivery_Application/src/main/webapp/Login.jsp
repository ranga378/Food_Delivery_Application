<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">
<title>Feast Login</title>

<link rel="stylesheet" href="css/Login.css">

<link rel="stylesheet"
href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">

</head>

<body>

<div class="container">

    <div class="left">

        <h1>Feast</h1>

        <p>
            Delicious Food Delivered To Your Doorstep
        </p>

    </div>

    <div class="right">

        <form action="LoginServlet" method="post">

            <h2>Login</h2>

            <input type="email"
                   name="email"
                   placeholder="Email Address"
                   required>

            <input type="password"
                   name="password"
                   placeholder="Password"
                   required>

            <button type="submit">
                Login
            </button>

            <p>
                New User?

                <a href="Register.jsp">
                    Register Here
                </a>
            </p>

        </form>

    </div>

</div>

</body>
</html>