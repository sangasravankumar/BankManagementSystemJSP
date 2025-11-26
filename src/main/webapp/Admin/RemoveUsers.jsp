
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
   
<%@ page import="java.sql.*, jakarta.servlet.http.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<% 
 

response.setContentType("text/html");
  String name = request.getParameter("name");
  if(name==null||name.isEmpty())
  {
	  out.println("Please the Enter the Details");
  }
  
  try{
	    Class.forName("com.mysql.cj.jdbc.Driver");
		String URL = "jdbc:mysql://localhost:3306/bank";
		String USER = "root";
		String PASSWORD = "123456";
		Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
		String query = "Delete from table Users where name=?";
		PreparedStatement pst = con.prepareStatement(query);
		pst.setString(1, name);
		int row=pst.executeUpdate();
		if(row>0)
		{
			out.println("delete successfully "+row+"person is "+ name);
		}
		else
		{
			out.println("Not Delete");
		}
  }
  catch(Exception e)
  {
	  out.println(e.getMessage()); 
  }
%>
</body>
</html>