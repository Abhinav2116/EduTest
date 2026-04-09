<%@ page import="java.sql.*" %>
<%
ResultSet rs = (ResultSet) request.getAttribute("questions");
%>

<!DOCTYPE html>
<html>
<head>
<title>Start Test</title>

<style>
body {
    font-family: 'Poppins', sans-serif;
    background: #f4f7fb;
    margin: 0;
}

.container {
    width: 70%;
    margin: auto;
    padding: 30px;
}

h2 {
    text-align: center;
    color: #1e88e5;
}

.question-card {
    background: white;
    padding: 20px;
    margin-bottom: 20px;
    border-radius: 12px;
    box-shadow: 0 6px 15px rgba(0,0,0,0.1);
}

.question {
    font-weight: bold;
    margin-bottom: 10px;
}

.option {
    margin: 8px 0;
}

.submit-btn {
    width: 100%;
    padding: 15px;
    background: #1e88e5;
    color: white;
    border: none;
    font-size: 18px;
    border-radius: 10px;
    cursor: pointer;
}

.submit-btn:hover {
    background: #1565c0;
}
</style>

</head>

<body>

<div class="container">

<h2> Test Questions</h2>

<form action="SubmitTestServlet" method="post">

<input type="hidden" name="testId" value="<%= request.getParameter("testId") %>">


<%
int count = 1;
boolean hasQuestions = false;

if(rs != null){
    while(rs.next()){
        hasQuestions = true;
%>

<div class="question-card">

    <div class="question">
        Q<%= count++ %>. <%= rs.getString("que") %>
    </div>

    <div class="option">
        <input type="radio" name="q<%= rs.getInt("qid") %>" value="A">
        <%= rs.getString("opt_a") %>
    </div>

    <div class="option">
        <input type="radio" name="q<%= rs.getInt("qid") %>" value="B">
        <%= rs.getString("opt_b") %>
    </div>

    <div class="option">
        <input type="radio" name="q<%= rs.getInt("qid") %>" value="C">
        <%= rs.getString("opt_c") %>
    </div>

    <div class="option">
        <input type="radio" name="q<%= rs.getInt("qid") %>" value="D">
        <%= rs.getString("opt_d") %>
    </div>

</div>

<%
    }
}
%>

<%
if(hasQuestions){
%>

    <button class="submit-btn">Submit Test</button>

<%
} else {
%>

    <p style="color:red; text-align:center; font-weight:bold; font-size:18px;">
         No questions assigned to this test!
    </p>

    <div style="text-align:center; margin-top:20px;">
        <a href="dashboard.jsp" 
           style="padding:10px 20px; background:#1e88e5; color:white; 
                  text-decoration:none; border-radius:8px;">
            Go to Dashboard
        </a>
    </div>

<%
}
%>
</form>

</div>

</body>
</html>