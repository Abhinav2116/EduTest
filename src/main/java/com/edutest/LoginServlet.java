package com.edutest;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/edutest", "root", "mysql@123");

            PreparedStatement ps = con.prepareStatement(
                    "SELECT user_id,password FROM users WHERE email=?");

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                if (password.equals(rs.getString("password"))) {

                    HttpSession session = request.getSession();
                    session.setAttribute("userId", rs.getInt("user_id"));

                    response.sendRedirect("dashboard.jsp");

                } else {
                    response.getWriter().println("Wrong Password");
                }
            } else {
                response.getWriter().println("User not found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}