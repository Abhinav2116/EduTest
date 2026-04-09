<%@ page import="java.sql.*" %>
<%@ page contentType="text/html; charset=UTF-8" %>

<%
HttpSession sessionObj = request.getSession(false);
if (sessionObj == null || sessionObj.getAttribute("userId") == null) {
    response.sendRedirect("login.jsp");
    return;
}

int userId = (Integer) sessionObj.getAttribute("userId");

// 🔥 DB VALUES
double avg = 0.0;
double os = 0.0, ds = 0.0, cpp = 0.0, aiml = 0.0, dbms = 0.0;

try {
    Class.forName("com.mysql.cj.jdbc.Driver");

    Connection con = DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/edutest", "root", "mysql@123");

    // 🔹 Average Score
    PreparedStatement ps = con.prepareStatement(
        "SELECT AVG(percent) FROM results WHERE user_id=?");
    ps.setInt(1, userId);

    ResultSet rs = ps.executeQuery();
    if (rs.next()) {
        avg = rs.getDouble(1);
    }

    // 🔹 Subject-wise Scores
    PreparedStatement ps2 = con.prepareStatement(
    "SELECT category, AVG(percent)AS avg_percent FROM results WHERE user_id=? GROUP BY category");
    ps2.setInt(1, userId);

    ResultSet rs2 = ps2.executeQuery();

    while (rs2.next()) {

        String cat = rs2.getString("category");
        double val = rs2.getDouble("avg_percent");

        if ("OS".equalsIgnoreCase(cat)) {
            os = val;
        }
        else if ("DS".equalsIgnoreCase(cat)) {
            ds = val;
        }
        else if ("CPP".equalsIgnoreCase(cat)) {
            cpp = val;
        }
        else if ("AIML".equalsIgnoreCase(cat)) {
            aiml = val;
        }
        else if ("DBMS".equalsIgnoreCase(cat)) {
            dbms = val;
        }
        
    }
    con.close();

} catch(Exception e) {
    out.println("<h3 style='color:red;'>Error: " + e.getMessage() + "</h3>");
}
%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>EduTest - My Results</title>

<style>
body {
    margin: 0;
    font-family: Poppins;
    background: #f4f7fb;
}

/* Sidebar */
.sidebar {
    width: 250px;
    height: 100vh;
    position: fixed;
    background: linear-gradient(135deg,#6db3f2,#1e88e5);
    color: white;
    padding: 20px;
}

.sidebar h2 {
    text-align: center;
}

.sidebar a {
    display: block;
    padding: 12px;
    color: white;
    text-decoration: none;
    margin: 10px 0;
}

.sidebar a:hover {
    background: rgba(255,255,255,0.2);
}

/* Content */
.content {
    margin-left: 260px;
    padding: 30px;
}

.card {
    background: white;
    padding: 20px;
    border-radius: 10px;
    margin-bottom: 20px;
}

.cards {
    display: flex;
    gap: 20px;
}

.big {
    font-size: 28px;
    font-weight: bold;
}

.bar {
    width: 100%;
    height: 10px;
    background: #ddd;
    border-radius: 10px;
}

.fill {
    height: 10px;
    background: #1e88e5;
    border-radius: 10px;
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
    <a href="myresultUser.jsp" 
   style="display:inline-block; margin-top:20px; padding:10px 15px; background:#1e88e5; color:white; text-decoration:none; border-radius:8px;">
   View Full Results →
</a>
</div>

<!-- Content -->
<div class="content">

<h2>Result Analysis</h2>

<div class="cards">

<div class="card">
    <h3>Average Score</h3>
    <p class="big"><%= String.format("%.1f", avg) %>%</p>
</div>

<div class="card">
    <h3>Best Subject</h3>
    <p class="big">
    <%
        String best = "OS";
        double bestVal = os;

        if (ds > bestVal) { best = "DS"; bestVal = ds; }
        if (cpp > bestVal) { best = "CPP"; bestVal = cpp; }
        if (aiml > bestVal) { best = "AIML"; bestVal = aiml; }
        if (dbms > bestVal) { best = "DBMS"; bestVal = dbms; }

        out.print(best);
    %>
    </p>
</div>

<div class="card">
    <h3>Needs Improvement</h3>
    <p class="big">
    <%
        String low = "OS";
        double lowVal = os;

        if (ds < lowVal) { low = "DS"; lowVal = ds; }
        if (cpp < lowVal) { low = "CPP"; lowVal = cpp; }
        if (aiml < lowVal) { low = "AIML"; lowVal = aiml; }
        if (dbms < lowVal) { low = "DBMS"; lowVal = dbms; }

        out.print(low);
    %>
    </p>
</div>

</div>

<!-- Subject bars -->
<div class="card">

<h3>Subject-wise Scores</h3>

<p>OS: <%= os %>%</p>
<div class="bar"><div class="fill" style="width:<%= os %>%"></div></div>

<p>DS: <%= ds %>%</p>
<div class="bar"><div class="fill" style="width:<%= ds %>%"></div></div>

<p>CPP: <%= cpp %>%</p>
<div class="bar"><div class="fill" style="width:<%= cpp %>%"></div></div>

<p>AIML: <%= aiml %>%</p>
<div class="bar"><div class="fill" style="width:<%= aiml %>%"></div></div>

<p>DBMS: <%= dbms %>%</p>
<div class="bar"><div class="fill" style="width:<%= dbms %>%"></div></div>

</div>

</div>

</body>
</html>