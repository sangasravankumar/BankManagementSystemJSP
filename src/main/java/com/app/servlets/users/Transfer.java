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

@WebServlet("/TransferServlet")
public class Transfer extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String fromAccount = request.getParameter("fromAccount");
		String toAccount = request.getParameter("toAccount");
		String amountStr = request.getParameter("amount");

		if (fromAccount == null || toAccount == null || amountStr == null || fromAccount.isEmpty()
				|| toAccount.isEmpty() || amountStr.isEmpty()) {
			response.getWriter().println("All fields are required!");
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

			// Check sender balance
			String checkBalance = "SELECT balance FROM accounts WHERE account_id=?";
			PreparedStatement pstCheck = con.prepareStatement(checkBalance);
			pstCheck.setString(1, fromAccount);
			ResultSet rs = pstCheck.executeQuery();

			if (!rs.next()) {
				con.rollback();
				response.getWriter().println("Sender account not found!");
				return;
			}

			BigDecimal balance = rs.getBigDecimal("balance");
			if (balance.compareTo(amount) < 0) {
				con.rollback();
				response.getWriter().println("Insufficient balance!");
				return;
			}

			// Check receiver account exists
			pstCheck = con.prepareStatement("SELECT balance FROM accounts WHERE account_id=?");
			pstCheck.setString(1, toAccount);
			ResultSet rs2 = pstCheck.executeQuery();
			if (!rs2.next()) {
				con.rollback();
				response.getWriter().println("Receiver account not found!");
				return;
			}

			// Deduct from sender
			String updateSender = "UPDATE accounts SET balance = balance - ? WHERE account_id=?";
			PreparedStatement pstUpdate = con.prepareStatement(updateSender);
			pstUpdate.setBigDecimal(1, amount);
			pstUpdate.setString(2, fromAccount);
			pstUpdate.executeUpdate();

			// Add to receiver
			String updateReceiver = "UPDATE accounts SET balance = balance + ? WHERE account_id=?";
			pstUpdate = con.prepareStatement(updateReceiver);
			pstUpdate.setBigDecimal(1, amount);
			pstUpdate.setString(2, toAccount);
			pstUpdate.executeUpdate();

			// Insert transaction for sender
			String insertSender = "INSERT INTO transactions(account_id, type, amount) VALUES (?, 'Transfer', ?)";
			PreparedStatement pstTrans = con.prepareStatement(insertSender);
			pstTrans.setString(1, fromAccount);
			pstTrans.setBigDecimal(2, amount);
			pstTrans.executeUpdate();

			// Insert transaction for receiver (optional)
			String insertReceiver = "INSERT INTO transactions(account_id, type, amount) VALUES (?, 'Deposit', ?)";
			pstTrans = con.prepareStatement(insertReceiver);
			pstTrans.setString(1, toAccount);
			pstTrans.setBigDecimal(2, amount);
			pstTrans.executeUpdate();

			con.commit();
			con.close();

			response.getWriter().println(
					"Transfer successful! Amount: " + amount + " transferred from " + fromAccount + " to " + toAccount);

		} catch (Exception e) {
			e.printStackTrace();
			response.getWriter().println("Database error: " + e.getMessage());
		}
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.getWriter().println("Please use POST method for transferring money.");
	}
}
