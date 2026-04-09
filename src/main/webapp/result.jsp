<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<title>Test Result</title>

<style>
body {
    font-family: 'Poppins', sans-serif;
    background: #f4f6f9;
    display: flex;
    justify-content: center;
    align-items: center;
    min-height: 100vh;
}
.card {
    background: white;
    padding: 30px;
    width: 420px;
    border-radius: 12px;
    box-shadow: 0 8px 20px rgba(0,0,0,0.15);
    text-align: center;
}
h2 { color: #1e88e5; margin-top: 0; }
.pass { color: green; font-weight: 600; }
.fail { color: red; font-weight: 600; }
.btn {
    display: inline-block;
    margin-top: 16px;
    padding: 10px 16px;
    background: #1e88e5;
    color: white;
    text-decoration: none;
    border-radius: 8px;
}
</style>
</head>

<body>

<div class="card">
    <h2>Test Result</h2>

    <%
        Integer score = (Integer) request.getAttribute("score");
        Integer total = (Integer) request.getAttribute("total");
        Double percent = (Double) request.getAttribute("percent");

        if (score == null || total == null || percent == null) {
    %>
        <p style="color:red;">Error loading result!</p>
        <a class="btn" href="dashboard.jsp">Back to Dashboard</a>
    <%
        } else {
            int wrong = total - score;
            String status = (percent >= 50) ? "PASS" : "FAIL";
    %>

        <p><b>Total Questions:</b> <%= total %></p>
        <p><b>Correct Answers:</b> <%= score %></p>
        <p><b>Wrong Answers:</b> <%= wrong %></p>
        <p><b>Percentage:</b> <%= String.format("%.2f", percent) %>%</p>

        <% if ("PASS".equals(status)) { %>
            <p class="pass">PASS 🎉</p>
        <% } else { %>
            <p class="fail">FAIL ❌</p>
        <% } %>

        <a class="btn" href="dashboard.jsp">Back to Dashboard</a>

    <%
        }
    %>

</div>

</body>
</html>