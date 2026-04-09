package com.edutest;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/QuestionBankServlet")
public class QuestionBankServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/edutest", "root", "mysql@123");

            // ✅ ADD QUESTION
            if ("add".equalsIgnoreCase(action)) {

                PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO questions (que, opt_a, opt_b, opt_c, opt_d, ans_opt, category) VALUES (?, ?, ?, ?, ?, ?, ?)");

                ps.setString(1, request.getParameter("question"));
                ps.setString(2, request.getParameter("optionA"));
                ps.setString(3, request.getParameter("optionB"));
                ps.setString(4, request.getParameter("optionC"));
                ps.setString(5, request.getParameter("optionD"));
                ps.setString(6, request.getParameter("answer"));
                ps.setString(7, request.getParameter("category"));

                ps.executeUpdate();
                con.close();

                // 🔥 SUCCESS MESSAGE
                response.sendRedirect("question_bank.jsp?added=1");
                return;
            }

            // ✅ DELETE QUESTION
            else if ("delete".equalsIgnoreCase(action)) {

            	PreparedStatement ps = con.prepareStatement(
            		    "DELETE FROM questions WHERE qid=?");

                ps.setInt(1, Integer.parseInt(request.getParameter("question_id")));
                ps.executeUpdate();
                con.close();

                // 🔥 DELETE MESSAGE
                response.sendRedirect("question_bank.jsp?deleted=1");
                return;
            }

        } catch (Exception e) {
            e.printStackTrace();

            // ❌ ERROR MESSAGE
            response.sendRedirect("question_bank.jsp?error=1");
        }
    }
}