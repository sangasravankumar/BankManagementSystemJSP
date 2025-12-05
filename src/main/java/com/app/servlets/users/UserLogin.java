package com.app.servlets.users;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

@WebServlet("/UserLogin")
public class UserLogin extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if(email == null || password == null || email.isEmpty() || password.isEmpty()) {
            out.println("<h3 style='color:red'>Please enter email and password!</h3>");
            out.println("<a href='index.html'>Back</a>");
            return;
        }

        try {
            // 1. Load JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Connect to database
            String URL = "jdbc:mysql://localhost:3306/bank";
            String USER = "root";
            String PASS = "123456";
            Connection con = DriverManager.getConnection(URL, USER, PASS);

            // 3. Prepare SQL query
            String query = "SELECT userid FROM users WHERE email=? AND password=?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, email);
            pst.setString(2, password);

            ResultSet rs = pst.executeQuery();

            // 4. Check login
            if(rs.next()) {
                // Successful login → redirect to dashboard
                response.sendRedirect("Users/UserDashboard.html");
            } else {
                out.println("<h3 style='color:red'>Invalid email or password!</h3>");
                out.println("<a href='index.html'>Try Again</a>");
            }

            rs.close();
            pst.close();
            con.close();

        } catch(Exception e) {
            e.printStackTrace();
            out.println("<h3 style='color:red'>Error: " + e.getMessage() + "</h3>");
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Optional: redirect GET to login page
        response.sendRedirect("index.html");
    }
}
