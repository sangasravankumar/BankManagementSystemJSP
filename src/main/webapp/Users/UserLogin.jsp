<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.sql.*, jakarta.servlet.http.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Registration</title>
</head>
<body>
	<%
	response.setContentType("text/html");
	String emaildata = request.getParameter("email");
	String passworddata = request.getParameter("password");

	if (emaildata == null || passworddata == null) {
		out.println("<h3 style='color:red'>Please enter email and password!</h3>");
		out.println("<a href='index.html'>Back</a>");
		return;
	}

	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		String URL = "jdbc:mysql://localhost:3306/mydb1";
		String USER = "root";
		String PASSWORD = "123456";
		Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

		String query = "SELECT userid FROM users WHERE email = ? AND password = ?";
		PreparedStatement pst = con.prepareStatement(query);
		pst.setString(1, emaildata);
		pst.setString(2, passworddata);
		ResultSet rs = pst.executeQuery();

		if (rs.next()) {
			RequestDispatcher rd = request.getRequestDispatcher("/Users/UserDashboard.html");
			rd.forward(request, response);
		} else {
			out.println("<h3 style='color:red'>Invalid email or password!</h3>");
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
