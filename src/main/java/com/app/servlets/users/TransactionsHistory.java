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


@WebServlet("/TransactionsHistory")
public class TransactionsHistory extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public TransactionsHistory() {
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
		String accountid = request.getParameter("accountid");

		if (accountid == null || accountid.isEmpty()) {
			out.println("<h3>Please enter Account ID.</h3>");
		} else {
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
				Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bank", "root", "123456");
				String query = "SELECT  t.transaction_id,t.account_id, u.name AS user_name,t.type,t.amount,t.date FROM transactions t	JOIN accounts a ON t.account_id = a.account_id 	JOIN users u ON a.user_id = u.userid WHERE t.account_id = ?";
				PreparedStatement pst = con.prepareStatement(query);
				pst.setString(1, accountid);
				ResultSet rs = pst.executeQuery();
				if (!rs.isBeforeFirst()) { // Check if ResultSet is empty
					out.println("<p>No transactions found for Account ID: " + accountid + "</p>");
				} else {
					out.println("<table>");
					out.println(
							"<tr><th>Transaction ID</th><th>Account ID</th><th>User Name</th><th>Type</th><th>Amount</th><th>Date</th></tr>");

					while (rs.next()) {
						out.println("<tr>");
						out.println("<td>" + rs.getInt("transaction_id") + "</td>");
						out.println("<td>" + rs.getString("account_id") + "</td>");
						out.println("<td>" + rs.getString("user_name") + "</td>");
						out.println("<td>" + rs.getString("type") + "</td>");
						out.println("<td>" + rs.getBigDecimal("amount") + "</td>");
						out.println("<td>" + rs.getTimestamp("date") + "</td>");
						out.println("</tr>");
					}

					out.println("</table>");

				}

				rs.close();
				pst.close();
				con.close();
			} catch (Exception e) {
				out.println("<p>Error: " + e.getMessage() + "</p>");
			}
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
