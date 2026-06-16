package com.bank.model;

import java.math.BigDecimal;

public class Account {
	private String     accountNo;
	private int        userId;
	private String     accountType;
	private BigDecimal balance;
	private String     status;

	public Account() {}

	public String     getAccountNo()              { return accountNo; }
	public void       setAccountNo(String a)      { this.accountNo = a; }
	public int        getUserId()                 { return userId; }
	public void       setUserId(int i)            { this.userId = i; }
	public String     getAccountType()            { return accountType; }
	public void       setAccountType(String t)    { this.accountType = t; }
	public BigDecimal getBalance()                { return balance; }
	public void       setBalance(BigDecimal b)    { this.balance = b; }
	public String     getStatus()                 { return status; }
	public void       setStatus(String s)         { this.status = s; }
}