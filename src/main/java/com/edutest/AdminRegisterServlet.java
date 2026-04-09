package com.edutest;

import java.io.IOException;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/AdminRegisterServlet")
public class AdminRegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String fullname = request.getParameter("Fullname");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmpassword");

        // ✅ Check password
        if (!password.equals(confirmPassword)) {
            response.sendRedirect("adminregister.jsp?msg=Password mismatch");
            return;
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/edutest", "root", "mysql@123");

            String sql = "INSERT INTO admin (fullname, email, password, mobile) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, fullname);
            ps.setString(2, email);
            ps.setString(3, password);
            ps.setString(4, mobile);

            int i = ps.executeUpdate();

            if (i > 0) {
                response.sendRedirect("adminlogin.jsp?msg=Registered Successfully");
            } else {
                response.sendRedirect("adminregister.jsp?msg=Registration Failed");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("ERROR: " + e.getMessage());
        }
    }
}