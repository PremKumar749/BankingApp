package com.bank.dao;

import com.bank.model.Account;
import com.bank.util.DBConnection;
import java.math.BigDecimal;
import java.sql.*;

public class AccountDAO {

	private Connection conn = DBConnection.getConnection();

	public Account getAccountByUserId(int userId) {
		try {
			PreparedStatement ps = conn.prepareStatement(
					"SELECT * FROM accounts WHERE user_id=? AND status='ACTIVE'");
			ps.setInt(1, userId);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				Account a = new Account();
				a.setAccountNo(rs.getString("account_no"));
				a.setUserId(rs.getInt("user_id"));
				a.setBalance(rs.getBigDecimal("balance"));
				a.setAccountType(rs.getString("account_type"));
				a.setStatus(rs.getString("status"));
				return a;
			}
		} catch (SQLException e) 
		{ e.printStackTrace(); }
		return null;
	}

	public Account getAccountByNo(String accountNo) {
		try {
			PreparedStatement ps = conn.prepareStatement(
					"SELECT * FROM accounts WHERE account_no=?");
			ps.setString(1, accountNo);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				Account a = new Account();
				a.setAccountNo(rs.getString("account_no"));
				a.setUserId(rs.getInt("user_id"));
				a.setBalance(rs.getBigDecimal("balance"));
				a.setAccountType(rs.getString("account_type"));
				a.setStatus(rs.getString("status"));
				return a;
			}
		} catch (SQLException e) { e.printStackTrace(); }
		return null;
	}

	public boolean deposit(String accountNo, BigDecimal amount, String desc) {
		try {
			conn.setAutoCommit(false);
			PreparedStatement ps = conn.prepareStatement(
					"UPDATE accounts SET balance = balance + ? WHERE account_no=?");
			ps.setBigDecimal(1, amount);
			ps.setString(2, accountNo);
			ps.executeUpdate();
			logTransaction(accountNo, "CREDIT", amount, desc);
			conn.commit();
			return true;
		} catch (SQLException e) {
			try { conn.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
			return false;
		} finally {
			try { conn.setAutoCommit(true); } catch (SQLException e) { e.printStackTrace(); }
		}
	}

	public String withdraw(String accountNo, BigDecimal amount, String desc) {
		try {
			conn.setAutoCommit(false);
			PreparedStatement cp = conn.prepareStatement(
					"SELECT balance FROM accounts WHERE account_no=? FOR UPDATE");
			cp.setString(1, accountNo);
			ResultSet rs = cp.executeQuery();
			if (!rs.next()) { conn.rollback(); return "Account not found"; }
			BigDecimal bal = rs.getBigDecimal("balance");
			BigDecimal min = new BigDecimal("500");
			if (bal.subtract(amount).compareTo(min) < 0) {
				conn.rollback();
				return "Insufficient balance (min Rs.500 must remain)";
			}
			PreparedStatement ps = conn.prepareStatement(
					"UPDATE accounts SET balance = balance - ? WHERE account_no=?");
			ps.setBigDecimal(1, amount);
			ps.setString(2, accountNo);
			ps.executeUpdate();
			logTransaction(accountNo, "DEBIT", amount, desc);
			conn.commit();
			return "success";
		} catch (SQLException e) {
			try { conn.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
			return "Error: " + e.getMessage();
		} finally {
			try { conn.setAutoCommit(true); } catch (SQLException e) { e.printStackTrace(); }
		}
	}

	public String transfer(String fromAcc, String toAcc, BigDecimal amount) {
		try {
			conn.setAutoCommit(false);
			if (getAccountByNo(toAcc) == null) { conn.rollback(); return "Receiver account not found"; }
			PreparedStatement cp = conn.prepareStatement(
					"SELECT balance FROM accounts WHERE account_no=? FOR UPDATE");
			cp.setString(1, fromAcc);
			ResultSet rs = cp.executeQuery();
			if (!rs.next()) { conn.rollback(); return "Sender account not found"; }
			BigDecimal bal = rs.getBigDecimal("balance");
			if (bal.subtract(amount).compareTo(new BigDecimal("500")) < 0) {
				conn.rollback(); return "Insufficient balance";
			}
			PreparedStatement dp = conn.prepareStatement(
					"UPDATE accounts SET balance = balance - ? WHERE account_no=?");
			dp.setBigDecimal(1, amount); dp.setString(2, fromAcc); dp.executeUpdate();
			PreparedStatement ap = conn.prepareStatement(
					"UPDATE accounts SET balance = balance + ? WHERE account_no=?");
			ap.setBigDecimal(1, amount); ap.setString(2, toAcc); ap.executeUpdate();
			logTransaction(fromAcc, "DEBIT",  amount, "Transfer to "   + toAcc);
			logTransaction(toAcc,   "CREDIT", amount, "Transfer from " + fromAcc);
			conn.commit();
			return "success";
		} catch (SQLException e) {
			try { conn.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
			return "Error: " + e.getMessage();
		} finally {
			try { conn.setAutoCommit(true); } catch (SQLException e) { e.printStackTrace(); }
		}
	}

	private void logTransaction(String accNo, String type, BigDecimal amount, String desc)
			throws SQLException {
		PreparedStatement ps = conn.prepareStatement(
				"INSERT INTO transactions (account_no,txn_type,amount,balance_after,description) " +
				"SELECT ?,?,?,balance,? FROM accounts WHERE account_no=?");
		ps.setString(1, accNo); ps.setString(2, type);
		ps.setBigDecimal(3, amount); ps.setString(4, desc); ps.setString(5, accNo);
		ps.executeUpdate();
	}
}