<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.sql.*, jakarta.servlet.http.*,java.io.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Registration</title>
</head>
<body>
	<%
response.setContentType("text/html");

String namedata = request.getParameter("name");

if (namedata == null) {
    out.println("<h3 style='color:red'>Please enter email and password!</h3>");
    out.println("<a href='index.html'>Back</a>");
    return;
}

try {
    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection con = DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/bank", "root", "123456");

    String query = "SELECT * FROM users WHERE name=?";
    PreparedStatement pst = con.prepareStatement(query);
    pst.setString(1, namedata);
    ResultSet rs = pst.executeQuery();

    if (rs.next()) {

    	out.println("<h2>Account Details</h2>");

		out.println("<table border='1' cellpadding='10'>");
		out.println(
				"<tr><th>userid</th><th>Name</th><th>Age</th><th>email</th><th>password</th><th>Address</th><th>phone</th></tr>");

		out.println("<tr>");
		out.println("<td>" + rs.getString("userid") + "</td>");
		out.println("<td>" + rs.getString("name") + "</td>");
		out.println("<td>" + rs.getInt("age") + "</td>");
		out.println("<td>" + rs.getString("email") + "</td>");
		out.println("<td>" + rs.getString("address") + "</td>");
		out.println("<td>" + rs.getString("phone") + "</td>");
		out.println("</tr>");
		out.println("</table>");

    } else {
        out.println("<h3 style='color:red'>Invalid name!</h3>");
        out.println("<a href='index.html'>Try Again</a>");
    }

    rs.close();
    pst.close();
    con.close();

} catch (Exception e) {
    e.printStackTrace();
    out.println("<h3 style='color:red'>Error: " + e.getMessage() + "</h3>");
}
%>
	
</body>
</html>
