<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>EduTest - User Registration</title>

<style>
@import url('https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600&display=swap');

body {
    font-family: 'Poppins', sans-serif;
    margin: 0;
    background: url('https://images.unsplash.com/photo-1522071820081-009f0129c71c') no-repeat center center/cover;
    display: flex;
    justify-content: center;
    align-items: center;
    height: 100vh;
}

.container {
    background: rgba(255,255,255,0.95);
    padding: 40px;
    width: 400px;
    border-radius: 12px;
    text-align: center;
    box-shadow: 0 6px 16px rgba(0,0,0,0.2);
}

h2 {
    color: #1e88e5;
}

input {
    width: 100%;
    padding: 12px;
    margin: 10px 0;
    border-radius: 6px;
    border: 1px solid #ccc;
}

input:focus {
    border-color: #1e88e5;
}

button {
    width: 100%;
    padding: 12px;
    background: linear-gradient(135deg, #6db3f2, #1e88e5);
    color: white;
    border: none;
    border-radius: 6px;
    cursor: pointer;
}

button:hover {
    background: #1565c0;
}

.footer {
    margin-top: 10px;
}
</style>
</head>

<body>

<div class="container">
    <h2>User Registration</h2>

    <form action="RegisterServlet" method="POST">
        <input type="text" name="name" placeholder="Full Name" required>
        <input type="email" name="email" placeholder="Email" required>
        <input type="text" name="mobile" placeholder="Mobile Number" required>
        <input type="password" name="password" placeholder="Password" required>

        <button type="submit">Register</button>
    </form>

    <div class="footer">
        <a href="login.jsp">Already have account? Login</a>
    </div>
</div>

</body>
</html>