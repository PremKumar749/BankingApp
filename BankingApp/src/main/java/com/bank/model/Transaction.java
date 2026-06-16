package com.bank.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class Transaction {
    private int        txnId;
    private String     accountNo;
    private String     txnType;
    private BigDecimal amount;
    private BigDecimal balanceAfter;
    private String     description;
    private Timestamp  txnDate;

    public Transaction() {}

    public int        getTxnId()                    { return txnId; }
    public void       setTxnId(int i)               { this.txnId = i; }
    public String     getAccountNo()                { return accountNo; }
    public void       setAccountNo(String a)        { this.accountNo = a; }
    public String     getTxnType()                  { return txnType; }
    public void       setTxnType(String t)          { this.txnType = t; }
    public BigDecimal getAmount()                   { return amount; }
    public void       setAmount(BigDecimal a)       { this.amount = a; }
    public BigDecimal getBalanceAfter()             { return balanceAfter; }
    public void       setBalanceAfter(BigDecimal b) { this.balanceAfter = b; }
    public String     getDescription()              { return description; }
    public void       setDescription(String d)      { this.description = d; }
    public Timestamp  getTxnDate()                  { return txnDate; }
    public void       setTxnDate(Timestamp t)       { this.txnDate = t; }
}