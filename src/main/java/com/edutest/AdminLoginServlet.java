package com.edutest;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/AdminLoginServlet")
public class AdminLoginServlet extends HttpServlet {

    // ✅ Database credentials
    private static final String DB_URL = "jdbc:mysql://localhost:3306/edutest";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "mysql@123";

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // ✅ Get form data
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {
            // ✅ Load driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // ✅ Create connection
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);

            // ✅ CORRECT QUERY (based on your table)
            String sql = "SELECT admin_id, password FROM admin WHERE email = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, email);

            ResultSet rs = stmt.executeQuery();

            // ✅ Check user exists
            if (rs.next()) {

                String storedPassword = rs.getString("password");

                // ✅ Check password
                if (password.equals(storedPassword)) {

                    // ✅ Create session
                    HttpSession session = request.getSession();

                    int adminId = rs.getInt("admin_id");

                    session.setAttribute("adminId", adminId);
                    session.setAttribute("adminEmail", email);

                    // ✅ Redirect to dashboard
                    response.sendRedirect("admindashboard.jsp");

                } else {
                    response.getWriter().println("<h2>❌ Invalid Password</h2>");
                }

            } else {
                response.getWriter().println("<h2>❌ Admin not found</h2>");
            }

            // ✅ Close connection
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();

            // ✅ Show error on screen (VERY IMPORTANT for debugging)
            response.getWriter().println("<h2>Error: " + e.getMessage() + "</h2>");
        }
    }
}