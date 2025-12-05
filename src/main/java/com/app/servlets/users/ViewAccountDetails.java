package com.app.servlets.users;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * Servlet implementation class ViewAccountDetails
 */
@WebServlet("/ViewAccountDetails")
public class ViewAccountDetails extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public ViewAccountDetails() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		String namedata = request.getParameter("name");

		if (namedata == null) {
			out.println("<h3 style='color:red'>Please enter email and password!</h3>");
			out.println("<a href='index.html'>Back</a>");
			return;
		}

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bank", "root", "123456");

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
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
