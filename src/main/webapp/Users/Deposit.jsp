<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.sql.*, jakarta.servlet.http.*,java.io.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Account Balance</title>
</head>
<body>
<%
    response.setContentType("text/html");
    String userid = request.getParameter("user_id");
    String accounttype = request.getParameter("account_type");
    String amountStr = request.getParameter("amount");

    if(userid == null || accounttype == null || amountStr == null || amountStr.isEmpty()) {
        out.println("Please fill all fields.");
        return;
    }

    float amount = 0;
    try {
        amount = Float.parseFloat(amountStr);
        if(amount <= 0) {
            out.println("Enter a valid amount greater than 0.");
            return;
        }
    } catch(NumberFormatException e) {
        out.println("Amount must be a number.");
        return;
    }

    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bank", "root","123456");
        String query = "UPDATE accounts SET balance = balance + ? WHERE user_id = ? AND account_type = ?";
        PreparedStatement pst = con.prepareStatement(query);
        pst.setFloat(1, amount);
        pst.setString(2, userid);
        pst.setString(3, accounttype);

        int rows = pst.executeUpdate();
        if(rows > 0) {
            out.println("Successfully updated " + rows + " account(s).");
        } else {
            out.println("No matching account found for the given User ID and Account Type.");
        }

        pst.close();
        con.close();
    } catch(Exception e) {
        out.println("Error: " + e);
    }
%>

</body>
</html>
