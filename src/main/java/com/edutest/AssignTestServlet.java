package com.edutest;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/AssignTestServlet")
public class AssignTestServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String testId = request.getParameter("test_id");
        String[] selectedQuestions = request.getParameterValues("selected_questions");

        if (testId == null || selectedQuestions == null || selectedQuestions.length == 0) {
            response.sendRedirect("categorize_questions.jsp?msg=invalid");
            return;
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/edutest", "root", "mysql@123");

            String sql = "INSERT INTO test_questions (test_id, question_id) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            for (String qid : selectedQuestions) {
                ps.setInt(1, Integer.parseInt(testId));   // ✅ FIXED
                ps.setInt(2, Integer.parseInt(qid));
                ps.executeUpdate();
            }

            con.close();

            // ✅ SUCCESS
            response.sendRedirect("categorize_questions.jsp?msg=success");

        } catch (Exception e) {
            e.printStackTrace();

            // ❌ ERROR
            response.sendRedirect("categorize_questions.jsp?msg=error");
        }
    }
}