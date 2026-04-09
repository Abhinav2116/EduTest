package com.edutest;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/StartTestServlet")
public class StartTestServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String testId = request.getParameter("testId");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/edutest", "root", "mysql@123");

            String query = "SELECT q.* FROM questions q " +
                           "JOIN test_questions tq ON q.qid = tq.question_id " +
                           "WHERE tq.test_id = ?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, Integer.parseInt(testId));

            ResultSet rs = ps.executeQuery();

            request.setAttribute("questions", rs);
            request.getRequestDispatcher("test.jsp").forward(request, response);

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}