<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*, jakarta.servlet.http.*" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Registration</title>
</head>
<body>
<%
    response.setContentType("text/html");

    // Database details
    String URL = "jdbc:mysql://localhost:3306/bank";
    String USER = "root";
    String PASSWORD = "123456";

    // Reading form parameters
    String adminid = request.getParameter("adminid");
    String name = request.getParameter("name");
    String Designation = request.getParameter("Designation");
    int age = Integer.parseInt(request.getParameter("age"));
    String email = request.getParameter("email");
    String password= request.getParameter("password");
    String address = request.getParameter("address");
    String phone = request.getParameter("phone");

    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        String query = "INSERT INTO Admins (adminid, name, Designation,age, email, password,address,phone) VALUES (?, ?, ?,?, ?, ?, ?,?)";

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pst = con.prepareStatement(query)) {
            pst.setString(1, adminid);
            pst.setString(2, name);
            pst.setString(3,Designation);
            pst.setInt(4, age);
            pst.setString(5, email);
            pst.setString(6, password);
            pst.setString(7, address);
            pst.setString(8, phone);

            int rows = pst.executeUpdate();

            if (rows > 0) {
                out.println("<h2>Employee registered successfully!</h2>");
            } else {
                out.println("<h2>Registration failed. Try again!</h2>");
            }
        }
    } catch (Exception e) {
        out.println("<h3 style='color:red;'>Error: " + e.getMessage() + "</h3>");
        e.printStackTrace();
    }
%>

                   <a href="index.html">Home</a>
</body>
</html>
