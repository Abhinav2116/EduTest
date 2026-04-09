<%@ page contentType="text/html; charset=UTF-8" %>
<%
HttpSession sessionObj = request.getSession(false);
if (sessionObj == null || sessionObj.getAttribute("userId") == null) {
    response.sendRedirect("login.jsp");
    return;
}
%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>EduTest - Technical Tests</title>

<style>
@import url('https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600&display=swap');

body {
    margin: 0;
    font-family: 'Poppins', sans-serif;
    background: #f4f6f9;
}

/* Sidebar */
.sidebar {
    width: 250px;
    height: 100vh;
    background: linear-gradient(135deg, #6db3f2, #1e88e5);
    position: fixed;
    color: white;
    padding-top: 20px;
}

.sidebar h2 {
    text-align: center;
    margin-bottom: 20px;
}

.sidebar a {
    display: block;
    color: white;
    text-decoration: none;
    padding: 12px 20px;
    transition: 0.3s;
}

.sidebar a:hover {
    background: rgba(255,255,255,0.2);
    padding-left: 25px;
}

/* Content */
.content {
    margin-left: 250px;
    padding: 40px;
}

.header {
    background: white;
    padding: 20px;
    border-radius: 10px;
    text-align: center;
    font-size: 22px;
    font-weight: bold;
    box-shadow: 0 4px 10px rgba(0,0,0,0.1);
}

/* Cards */
.card-container {
    display: grid;
    grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
    gap: 20px;
    margin-top: 30px;
}

.card {
    background: white;
    padding: 25px;
    border-radius: 12px;
    text-align: center;
    box-shadow: 0 6px 16px rgba(0,0,0,0.1);
    transition: 0.3s;
}

.card:hover {
    transform: scale(1.05);
}

.card h3 {
    margin-bottom: 15px;
}

/* Button */
.btn {
    display: inline-block;
    padding: 10px 20px;
    background: #1e88e5;
    color: white;
    border-radius: 6px;
    text-decoration: none;
    transition: 0.3s;
}

.btn:hover {
    background: #1565c0;
}

/* Responsive */
@media(max-width:768px){
    .sidebar{
        width:100%;
        height:auto;
        position:relative;
    }
    .content{
        margin-left:0;
    }
}
</style>
</head>

<body>

<!-- Sidebar -->
<div class="sidebar">
    <h2>EduTest</h2>
    <a href="dashboard.jsp">Dashboard</a>
    <a href="RandomQuestionsServlet">Mock Tests</a>
    <a href="technicaltest.jsp">Technical Tests</a>
    <a href="myresult.jsp">My Results</a>
    <a href="LogoutServlet">Logout</a>
</div>

<!-- Content -->
<div class="content">

    <div class="header">Technical Tests</div>

    <div class="card-container">

        <div class="card">
            <h3>Operating System</h3>
            <a href="RandomQuestionsServlet?category=OS" class="btn">Start Test</a>
        </div>

        <div class="card">
            <h3>Data Structures</h3>
            <a href="RandomQuestionsServlet?category=DS" class="btn">Start Test</a>
        </div>

        <div class="card">
            <h3>C++ Programming</h3>
            <a href="RandomQuestionsServlet?category=CPP" class="btn">Start Test</a>
        </div>

        <div class="card">
            <h3>AI / ML</h3>
            <a href="RandomQuestionsServlet?category=AIML" class="btn">Start Test</a>
        </div>

        <div class="card">
            <h3>DBMS</h3>
            <a href="RandomQuestionsServlet?category=DBMS" class="btn">Start Test</a>
        </div>

    </div>

</div>

</body>
</html>