package com.edutest;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/LogoutServlet")
public class LogoutServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session != null) {

            // 🔹 CHECK ROLE BEFORE INVALIDATE
            boolean isAdmin = session.getAttribute("adminId") != null;
            boolean isUser = session.getAttribute("userId") != null;

            session.invalidate(); // destroy session

            // 🔹 REDIRECT BASED ON ROLE
            if (isAdmin) {
                response.sendRedirect("adminlogin.jsp");
            } else if (isUser) {
                response.sendRedirect("login.jsp");
            } else {
                response.sendRedirect("login.jsp");
            }

        } else {
            response.sendRedirect("login.jsp");
        }
    }
}