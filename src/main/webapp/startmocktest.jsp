<%@ page import="java.sql.*, javax.servlet.http.*" %>
<%@ page contentType="text/html; charset=UTF-8" %>

<%
HttpSession sessionObj = request.getSession(false);
if (sessionObj == null || sessionObj.getAttribute("userId") == null) {
    response.sendRedirect("login.jsp");
    return;
}

String category = request.getParameter("category");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Mock Test</title>
</head>
<body>

<h2>Mock Test - <%= category %></h2>

<form action="SubmitTestServlet" method="POST">

<!-- ✅ VERY IMPORTANT -->
<input type="hidden" name="category" value="<%= category %>">

<%
try {
    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection con = DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/edutest", "root", "mysql@123");

    PreparedStatement ps = con.prepareStatement(
        "SELECT * FROM questions WHERE category=? LIMIT 10");

    ps.setString(1, category);
    ResultSet rs = ps.executeQuery();

    int i = 1;

    while (rs.next()) {
        int qid = rs.getInt("qid");
%>

<p><b><%= i %>. <%= rs.getString("que") %></b></p>

<input type="radio" name="answer_<%= qid %>" value="A"> <%= rs.getString("opt_a") %><br>
<input type="radio" name="answer_<%= qid %>" value="B"> <%= rs.getString("opt_b") %><br>
<input type="radio" name="answer_<%= qid %>" value="C"> <%= rs.getString("opt_c") %><br>
<input type="radio" name="answer_<%= qid %>" value="D"> <%= rs.getString("opt_d") %><br><br>

<%
        i++;
    }
    con.close();

} catch (Exception e) {
    out.println("Error: " + e.getMessage());
}
%>

<button type="submit">Submit Test</button>

</form>

<br><br>

<!-- ✅ FIXED -->
<a href="LogoutServlet">Logout</a>

</body>
</html>