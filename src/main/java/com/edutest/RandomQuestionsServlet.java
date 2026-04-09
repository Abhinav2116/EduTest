package com.edutest;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/RandomQuestionsServlet")
public class RandomQuestionsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	String examId = request.getParameter("examId");
    	
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/edutest", "root", "mysql@123");

            // ✅ GET CATEGORY (MULTIPLE OR SINGLE)
            String[] selectedCategories = request.getParameterValues("category");

            // ✅ HANDLE SINGLE CATEGORY (?category=CPP)
            if (selectedCategories == null) {
                String singleCategory = request.getParameter("category");
                if (singleCategory != null) {
                    selectedCategories = new String[]{singleCategory};
                }
            }

            // =========================================================
            // ✅ STEP 1: SHOW CATEGORY UI (NEW BEAUTIFUL UI)
            // =========================================================
            if (selectedCategories == null || selectedCategories.length == 0) {

                out.println("<html><head><title>Select Categories</title>");

                out.println("<style>");
                out.println("body { font-family: 'Poppins', sans-serif; background:#f4f6f9; margin:0; }");

                out.println(".container { max-width:600px; margin:60px auto; background:white; padding:30px; border-radius:12px; box-shadow:0 6px 16px rgba(0,0,0,0.1); }");

                out.println("h2 { text-align:center; color:#1e88e5; margin-bottom:20px; }");

                out.println(".category { display:flex; align-items:center; padding:12px; margin:10px 0; border-radius:8px; background:#f1f5ff; cursor:pointer; transition:0.3s; }");
                out.println(".category:hover { background:#dbe6ff; }");

                out.println(".category input { margin-right:10px; transform:scale(1.2); }");

                out.println(".btn { width:100%; padding:12px; background:#1e88e5; color:white; border:none; border-radius:8px; font-size:16px; cursor:pointer; margin-top:15px; }");
                out.println(".btn:hover { background:#1565c0; }");

                out.println(".select-all { margin-bottom:15px; display:flex; align-items:center; }");

                out.println("</style>");
                out.println("</head><body>");

                out.println("<div class='container'>");
                out.println("<h2>Select Categories</h2>");

                out.println("<form action='RandomQuestionsServlet' method='GET'>");

                // Select All
                out.println("<div class='select-all'>");
                out.println("<input type='checkbox' onclick='toggleAll(this)'> <b>Select All</b>");
                out.println("</div>");

                // Categories
                out.println("<label class='category'><input type='checkbox' name='category' value='OS'> Operating System</label>");
                out.println("<label class='category'><input type='checkbox' name='category' value='DBMS'> DBMS</label>");
                out.println("<label class='category'><input type='checkbox' name='category' value='AIML'> AI / ML</label>");
                out.println("<label class='category'><input type='checkbox' name='category' value='DS'> Data Structures</label>");
                out.println("<label class='category'><input type='checkbox' name='category' value='CPP'> C++ Programming</label>");

                out.println("<button type='submit' class='btn'>Start Test</button>");

                out.println("</form>");
                out.println("</div>");

                // JS
                out.println("<script>");
                out.println("function toggleAll(source) {");
                out.println("let checkboxes = document.getElementsByName('category');");
                out.println("for(let i=0;i<checkboxes.length;i++){ checkboxes[i].checked = source.checked; }");
                out.println("}");
                out.println("</script>");

                out.println("</body></html>");

                return; // 🚨 VERY IMPORTANT
            }

            // =========================================================
            // ✅ STEP 2: SHOW QUESTIONS
            // =========================================================

            out.println("<html><head><title>Random Questions</title>");
            out.println("<style>");
            out.println("body { font-family: 'Poppins', sans-serif; background:#f4f6f9; padding:20px; }");
            out.println(".container { max-width:800px; margin:auto; }");
            out.println(".question { background:white; padding:15px; margin:15px 0; border-radius:10px; box-shadow:0 4px 10px rgba(0,0,0,0.1);} ");
            out.println("</style></head><body>");

            out.println("<div class='container'>");
            out.println("<h2>10 Random Questions</h2>");

            // SQL Query
            StringBuilder sql = new StringBuilder("SELECT * FROM questions WHERE category IN (");

            for (int i = 0; i < selectedCategories.length; i++) {
                sql.append("?");
                if (i < selectedCategories.length - 1) {
                    sql.append(",");
                }
            }

            sql.append(") ORDER BY RAND() LIMIT 10");

            PreparedStatement ps = con.prepareStatement(sql.toString());

            for (int i = 0; i < selectedCategories.length; i++) {
                ps.setString(i + 1, selectedCategories[i]);
            }

            ResultSet rs = ps.executeQuery();

            out.println("<form action='SubmitTestServlet' method='POST'>");

            // send categories
            String finalCategory;

            if (selectedCategories.length == 1) {
                finalCategory = selectedCategories[0];  // single category
            } else {
                finalCategory = "Mixed"; // multiple categories
            }

            out.println("<input type='hidden' name='category' value='" + finalCategory + "'>");

            boolean hasQuestions = false;

            while (rs.next()) {
                hasQuestions = true;

                int qid = rs.getInt("qid");

                out.println("<div class='question'>");

                out.println("<p><b>" + rs.getString("que") + "</b></p>");

                out.println("<input type='radio' name='answer_" + qid + "' value='A'> " + rs.getString("opt_a") + "<br>");
                out.println("<input type='radio' name='answer_" + qid + "' value='B'> " + rs.getString("opt_b") + "<br>");
                out.println("<input type='radio' name='answer_" + qid + "' value='C'> " + rs.getString("opt_c") + "<br>");
                out.println("<input type='radio' name='answer_" + qid + "' value='D'> " + rs.getString("opt_d") + "<br>");

                out.println("</div>");
            }

            if (!hasQuestions) {
                out.println("<h3>No questions found!</h3>");
            } else {
                out.println("<br><input type='submit' value='Submit Test'>");
            }

            out.println("</form>");
            out.println("</div></body></html>");

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
        }
    }
}