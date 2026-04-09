<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.sql.*" %>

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
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>EduTest - User Dashboard</title>

<style>
@import url('https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600&display=swap');

body {
    margin: 0;
    font-family: 'Poppins', sans-serif;
    background: linear-gradient(135deg, #f4f7fb, #eaf2ff);
}

.layout {
    display: flex;
}

.sidebar {
    width: 260px;
    height: 100vh;
    background: linear-gradient(135deg, #6db3f2, #1e88e5);
    color: white;
    position: fixed;
    padding: 20px;
}

.sidebar h2 {
    text-align: center;
}

.sidebar a {
    display: block;
    color: white;
    text-decoration: none;
    padding: 12px;
    margin: 8px 0;
    border-radius: 8px;
}

.sidebar a:hover {
    background: rgba(255,255,255,0.2);
}

.content {
    margin-left: 260px;
    padding: 30px;
    width: calc(100% - 260px);
}

.header {
    background: white;
    padding: 20px;
    border-radius: 12px;
    margin-bottom: 20px;
    display: flex;
    justify-content: space-between;
}

.grid {
    display: grid;
    grid-template-columns: repeat(auto-fit, minmax(260px, 1fr));
    gap: 20px;
}

.card {
    background: white;
    padding: 20px;
    border-radius: 12px;
}

.btn {
    background: #1e88e5;
    color: white;
    padding: 10px 14px;
    text-decoration: none;
    border-radius: 6px;
    display: inline-block;
}

.btn-outline {
    background: white;
    color: #1e88e5;
    border: 1px solid #ccc;
}
</style>

</head>
<body>

<div class="layout">

<!-- Sidebar -->
<div class="sidebar">
    <h2>EduTest</h2>
    <a href="dashboard.jsp">Dashboard</a>
    <a href="RandomQuestionsServlet">Start Test</a>
    <a href="myresult.jsp">My Results</a>
    <a href="homepage.jsp">Home</a>
    <a href="LogoutServlet">Logout</a>
</div>

<!-- Content -->
<div class="content">

<div class="header">
    <div>
        <h2>Welcome to your Dashboard</h2>
        <p>Start your test, view results, and continue your preparation.</p>
      </div>
    <!--  <a class="btn" href="RandomQuestionsServlet">Start Test</a>-->
</div>

<div class="grid">

<!-- Start Test -->
<div class="card">
    <h3>Start a New Test</h3>
    <p>Choose categories and get random questions.</p>
    <a class="btn" href="RandomQuestionsServlet">Start Test</a>
</div>

<!-- Results -->
<div class="card">
    <h3>View My Results</h3>
    <p>Check your previous attempts and performance.</p>
    <a class="btn-outline btn" href="myresult.jsp">Open Results</a>
</div>

<!-- Quick -->
<div class="card">
    <h3>Quick Actions</h3>
    <a class="btn-outline btn" href="homepage.jsp">Home</a>
    <a class="btn-outline btn" href="LogoutServlet">Logout</a>
</div>

<!-- 🔥 NEW: Upcoming Tests -->
<div class="card">
    <h3>Upcoming Tests</h3>

    <table style="width:100%; border-collapse: collapse;">
        <tr style="background:#1e88e5; color:white;">
            <th>Exam</th>
            <th>Date</th>
            <th>Time</th>
            <th>Action</th>
        </tr>

<%
try {
    Class.forName("com.mysql.cj.jdbc.Driver");

    Connection con = DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/edutest", "root", "mysql@123");

    Statement st = con.createStatement();

    ResultSet rs = st.executeQuery("SELECT * FROM exams ORDER BY exam_date");

    while(rs.next()) {
%>

<tr style="text-align:center;">
    <td><%= rs.getString("exam_name") %></td>
    <td><%= rs.getString("exam_date") %></td>
    <td><%= rs.getString("exam_time") %></td>

    <td>
        <a href="StartTestServlet?testId=<%= rs.getInt("exam_id") %>" class="btn">
    Start
</a>
    </td>
</tr>

<%
    }

    con.close();

} catch(Exception e) {
%>
<tr>
    <td colspan="4">Error: <%= e.getMessage() %></td>
</tr>
<%
}
%>

    </table>
</div>

</div>
</div>
</div>

</body>
</html>