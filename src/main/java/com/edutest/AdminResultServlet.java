package com.edutest;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/AdminResultsServlet")
public class AdminResultServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<html><head><title>Results Overview</title>");
        out.println("<style>");
        out.println("table { width: 100%; border-collapse: collapse; }");
        out.println("th, td { border: 1px solid #ddd; padding: 10px; text-align: center; }");
        out.println("th { background-color: #1e88e5; color: white; }");
        out.println("</style></head><body>");

        out.println("<h2>Admin Panel - Student Results</h2>");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/edutest", "root", "mysql@123");

            // ✅ FINAL PROFESSIONAL QUERY
            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM results WHERE total_que > 0 ORDER BY percent DESC");

            ResultSet rs = ps.executeQuery();

            out.println("<table>");
            out.println("<tr>");
            out.println("<th>User ID</th>");
            out.println("<th>Total Questions</th>");
            out.println("<th>Correct</th>");
            out.println("<th>Wrong</th>");
            out.println("<th>Percentage</th>");
            out.println("<th>Category</th>");   // ✅ NEW
            out.println("<th>Status</th>");
            out.println("</tr>");

            while (rs.next()) {

                int userId = rs.getInt("user_id");
                int totalQuestions = rs.getInt("total_que");
                int correctAnswers = rs.getInt("correct_ans");
                int wrongAnswers = rs.getInt("wrong_ans");
                float percent = rs.getFloat("percent");
                String category = rs.getString("category");

                // ✅ STATUS + COLOR
                String status = (percent >= 50) ? "PASS" : "FAIL";
                String color = (percent >= 50) ? "green" : "red";

                out.println("<tr>");
                out.println("<td>" + userId + "</td>");
                out.println("<td>" + totalQuestions + "</td>");
                out.println("<td>" + correctAnswers + "</td>");
                out.println("<td>" + wrongAnswers + "</td>");
                out.println("<td>" + percent + "%</td>");
                out.println("<td>" + category + "</td>"); // ✅ NEW
                out.println("<td style='color:" + color + "; font-weight:bold;'>" + status + "</td>");
                out.println("</tr>");
            }

            out.println("</table>");
            con.close();

        } catch (Exception e) {
            out.println("<p>Error: " + e.getMessage() + "</p>");
        }

        out.println("</body></html>");
    }
}