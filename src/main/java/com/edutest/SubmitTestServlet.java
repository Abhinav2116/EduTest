package com.edutest;

import java.io.IOException;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/SubmitTestServlet")
public class SubmitTestServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        int userId = (int) session.getAttribute("userId");

        int total = 0;
        int correct = 0;
        int wrong = 0;
        int score = 0;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/edutest", "root", "mysql@123");

            int testId = Integer.parseInt(request.getParameter("testId"));

            // ✅ ONLY assigned questions
            String query = "SELECT q.qid, q.ans_opt, q.category FROM questions q " +
                           "JOIN test_questions t ON q.qid = t.question_id " +
                           "WHERE t.test_id=?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, testId);

            ResultSet rs = ps.executeQuery();

            String category = "Mixed";

            while (rs.next()) {
                int qid = rs.getInt("qid");
                String correctAns = rs.getString("ans_opt");
                category = rs.getString("category");

                String userAns = request.getParameter("q" + qid);

                if (userAns != null) {
                    total++;

                    if (userAns.equals(correctAns)) {
                        correct++;
                        score++;
                    } else {
                        wrong++;
                    }
                }
            }

            double percent = (total > 0) ? (score * 100.0 / total) : 0;

            // ✅ SAVE RESULT
            PreparedStatement ps2 = con.prepareStatement(
                "INSERT INTO results(user_id, total_que, correct_ans, wrong_ans, marks, percent, category) VALUES(?,?,?,?,?,?,?)"
            );

            ps2.setInt(1, userId);
            ps2.setInt(2, total);
            ps2.setInt(3, correct);
            ps2.setInt(4, wrong);
            ps2.setInt(5, score);
            ps2.setDouble(6, percent);
            ps2.setString(7, category);

            ps2.executeUpdate();

            con.close();

            // ✅ SEND RESULT
            request.setAttribute("score", score);
            request.setAttribute("total", total);
            request.setAttribute("percent", percent);

            request.getRequestDispatcher("result.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}