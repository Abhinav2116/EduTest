<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Registration - EduTest</title>

    <style>
        @import url('https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600&display=swap');

        body {
            font-family: 'Poppins', sans-serif;
            margin: 0;
            padding: 0;
            background: url('https://images.unsplash.com/photo-1522071820081-009f0129c71c') no-repeat center center/cover;
            display: flex;
            align-items: center;
            justify-content: center;
            height: 100vh;
        }

        .container {
            background: rgba(255, 255, 255, 0.95);
            padding: 40px;
            width: 400px;
            border-radius: 12px;
            box-shadow: 0 6px 16px rgba(0, 0, 0, 0.2);
            text-align: center;
        }

        h2 {
            margin-bottom: 20px;
            color: #1e88e5;
        }

        input {
            width: 100%;
            padding: 12px;
            margin: 10px 0;
            border: 1px solid #ccc;
            border-radius: 6px;
            font-size: 16px;
        }

        input:focus {
            border-color: #1e88e5;
            box-shadow: 0 0 8px rgba(30, 136, 229, 0.3);
            outline: none;
        }

        input[type="submit"] {
            background: linear-gradient(135deg, #6db3f2, #1e88e5);
            color: white;
            font-size: 18px;
            cursor: pointer;
        }

        input[type="submit"]:hover {
            background: linear-gradient(135deg, #1e88e5, #1565c0);
            transform: scale(1.05);
        }

        .footer {
            margin-top: 15px;
        }

        .footer a {
            color: #1e88e5;
            text-decoration: none;
        }

        .footer a:hover {
            text-decoration: underline;
        }

        .message {
            margin-bottom: 10px;
            font-weight: bold;
        }

        .success {
            color: green;
        }

        .error {
            color: red;
        }
    </style>
</head>

<body>

<div class="container">
    <h2>Admin Registration</h2>

    <!-- ✅ MESSAGE DISPLAY -->
    <%
        String msg = request.getParameter("msg");
        if (msg != null) {
    %>
        <p class="message success"><%= msg %></p>
    <%
        }
    %>

    <!-- ✅ REGISTER FORM -->
    <form action="AdminRegisterServlet" method="POST">

        <input type="text" name="Fullname" placeholder="Enter Your Full Name" required>

        <input type="email" name="email" placeholder="Enter Your Email" required>

        <input type="text" name="mobile" placeholder="Enter Your Mobile Number" required>

        <input type="password" name="password" placeholder="Enter Your Password" required>

        <input type="password" name="confirmpassword" placeholder="Confirm Your Password" required>

        <input type="submit" value="Register">

    </form>

    <div class="footer">
        <p>Already have an account?
            <a href="adminlogin.jsp">Login here</a> /
            <a href="homepage.jsp">Home</a>
        </p>
    </div>
</div>

</body>
</html>