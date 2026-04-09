<%@ page import="java.sql.*, javax.servlet.http.*" %>
<%@ page contentType="text/html; charset=UTF-8" %>

<%
    HttpSession sessionObj = request.getSession(false);

    if (sessionObj == null || sessionObj.getAttribute("userId") == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    int userId = (Integer) sessionObj.getAttribute("userId");
%>

<!DOCTYPE html>
<html>
<head>
<title>My Results</title>

<style>
body {
    font-family: Arial;
    background: #f4f6f9;
    padding: 40px;
}

.container {
    width: 80%;
    margin: auto;
    background: white;
    padding: 20px;
    border-radius: 10px;
}

h2 {
    text-align: center;
    color: #1e88e5;
}

table {
    width: 100%;
    border-collapse: collapse;
    margin-top: 20px;
}

th, td {
    padding: 12px;
    border: 1px solid #ddd;
    text-align: center;
}

th {
    background: #1e88e5;
    color: white;
}

.pass {
    color: green;
    font-weight: bold;
}

.fail {
    color: red;
    font-weight: bold;
}

</style>
</head>

<body>

<div class="container">
<h2>My Test Results</h2>

<table>
<tr>
    <th>Category</th>
    <th>Total Questions</th>
    <th>Correct</th>
    <th>Wrong</th>
    <th>Percentage</th>
    <th>Status</th>
</tr>

<%
try {
    Class.forName("com.mysql.cj.jdbc.Driver");

    Connection con = DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/edutest", "root", "mysql@123");

    PreparedStatement ps = con.prepareStatement(
        "SELECT * FROM results WHERE user_id=? AND total_que > 0 ORDER BY percent DESC");

    ps.setInt(1, userId);

    ResultSet rs = ps.executeQuery();

    boolean hasData = false;

    while (rs.next()) {
        hasData = true;

        float percent = rs.getFloat("percent");
        String status = (percent >= 50) ? "PASS" : "FAIL";
%>

<tr>
    <td><%= rs.getString("category") %></td>
    <td><%= rs.getInt("total_que") %></td>
    <td><%= rs.getInt("correct_ans") %></td>
    <td><%= rs.getInt("wrong_ans") %></td>
    <td><%= percent %>%</td>

    <td class="<%= (percent >= 50) ? "pass" : "fail" %>">
        <%= status %>
    </td>
</tr>

<%
    }

    if (!hasData) {
%>
<tr>
    <td colspan="6">No results found</td>
</tr>
<%
    }

    con.close();

} catch (Exception e) {
    out.println("<tr><td colspan='6'>Error: " + e.getMessage() + "</td></tr>");
}
%>

</table>

<br><br>

<center>
<a href="myresult.jsp"><button>⬅ Back to Dashboard</button></a>
</center>

</div>

</body>
</html>