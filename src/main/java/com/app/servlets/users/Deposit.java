package com.app.servlets.users;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/DepositServlet")
public class Deposit extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String accountId = request.getParameter("accountid");
		String amountStr = request.getParameter("amount");

		if (accountId == null || accountId.isEmpty() || amountStr == null || amountStr.isEmpty()) {
			response.getWriter().println("Account ID and Amount are required!");
			return;
		}

		BigDecimal amount;
		try {
			amount = new BigDecimal(amountStr);
		} catch (NumberFormatException e) {
			response.getWriter().println("Invalid amount format!");
			return;
		}

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bank", "root", "123456");

			// 1. Check if account exists
			String checkAccount = "SELECT balance FROM accounts WHERE account_id = ?";
			PreparedStatement pstCheck = con.prepareStatement(checkAccount);
			pstCheck.setString(1, accountId);
			ResultSet rs = pstCheck.executeQuery();

			if (!rs.next()) {
				con.rollback();
				response.getWriter().println("Account not found!");
				return;
			}

			// 2. Update account balance
			String updateBalance = "UPDATE accounts SET balance = balance + ? WHERE account_id = ?";
			PreparedStatement pstUpdate = con.prepareStatement(updateBalance);
			pstUpdate.setBigDecimal(1, amount);
			pstUpdate.setString(2, accountId);
			pstUpdate.executeUpdate();

			// 3. Insert transaction record
			String insertTransaction = "INSERT INTO transactions(account_id, type, amount) VALUES (?, 'Deposit', ?)";
			PreparedStatement pstTrans = con.prepareStatement(insertTransaction);
			pstTrans.setString(1, accountId);
			pstTrans.setBigDecimal(2, amount);
			pstTrans.executeUpdate();

			con.commit();
			con.close();

			response.getWriter()
					.println("Deposit successful! Amount " + amount + " credited to Account ID: " + accountId);

		} catch (Exception e) {
			e.printStackTrace();
			response.getWriter().println("Database error: " + e.getMessage());
		}
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.getWriter().println("Please use POST method to deposit money.");
	}
}
