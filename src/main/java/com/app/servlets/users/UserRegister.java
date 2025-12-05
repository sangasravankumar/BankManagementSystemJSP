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

/**
 * Servlet implementation class UserRegister
 */
@WebServlet("/UserRegister")
public class UserRegister extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public UserRegister() {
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

		// Database details
		String URL = "jdbc:mysql://localhost:3306/bank";
		String USER = "root";
		String PASSWORD = "123456";

		// Reading form parameters
		String userid = request.getParameter("userid");
		String name = request.getParameter("name");
		int age = Integer.parseInt(request.getParameter("age"));
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		String address = request.getParameter("address");
		String phone = request.getParameter("phone");

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			String query = "INSERT INTO users (userid, name, age, email, password,address,phone) VALUES (?, ?, ?, ?, ?, ?,?)";

			try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
					PreparedStatement pst = con.prepareStatement(query)) {

				pst.setString(1, userid);
				pst.setString(2, name);
				pst.setInt(3, age);
				pst.setString(4, email);
				pst.setString(5, password);
				pst.setString(6, address);
				pst.setString(7, phone);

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
