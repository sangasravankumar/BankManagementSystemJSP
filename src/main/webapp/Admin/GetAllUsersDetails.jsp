<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.sql.*" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Users Details</title>
<style>
    table { 
        border-collapse: collapse; 
        width: 80%; 
        margin: 50px auto; 
    }
    th, td { 
        border: 1px solid #000; 
        padding: 10px; 
        text-align: center; 
    }
    th { background-color: #f2f2f2; }
    tr:nth-child(even) { background-color: #f9f9f9; }
</style>
</head>
<body>
<%
response.setContentType("text/html");

try {
    Class.forName("com.mysql.cj.jdbc.Driver");
    String URL = "jdbc:mysql://localhost:3306/bank";
    String USER = "root";
    String PASSWORD = "123456";
    Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

    String query = "SELECT * FROM users";
    PreparedStatement pst = con.prepareStatement(query);
    ResultSet rs = pst.executeQuery();

    // Create table once
    out.println("<table>");
    out.println("<tr><th>UserID</th><th>Name</th><th>Age</th><th>Email</th><th>Password</th><th>Address</th><th>Phone</th></tr>");

    while(rs.next()) {
        out.println("<tr>");
        out.println("<td>" + rs.getString("userid") + "</td>");
        out.println("<td>" + rs.getString("name") + "</td>");
        out.println("<td>" + rs.getInt("age") + "</td>");
        out.println("<td>" + rs.getString("email") + "</td>");
        out.println("<td>" + rs.getString("password") + "</td>");
        out.println("<td>" + rs.getString("address") + "</td>");
        out.println("<td>" + rs.getString("phone") + "</td>");
        out.println("</tr>");
    }

    out.println("</table>");

    rs.close();
    pst.close();
    con.close();

} catch(Exception e) {
    out.println("<p style='color:red'>" + e.getMessage() + "</p>");
}
%>
</body>
</html>
