package com.banking.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public abstract class Account {
    private long accountNumber;
    private int customerId;
    private BigDecimal balance;
    private LocalDate createdDate;

    public Account(long accountNumber, int customerId, BigDecimal balance, LocalDate createdDate) {
		super();
		this.accountNumber = accountNumber;
		this.customerId = customerId;
		this.balance = balance;
		this.createdDate = createdDate;
	}

	public long getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(long accountNumber) {
		this.accountNumber = accountNumber;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public BigDecimal getBalance() {
		return balance;
	}

	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}

	public LocalDate getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(LocalDate createdDate) {
		this.createdDate = createdDate;
	}

	// Each account type supplies its own answer (polymorphism).
    public abstract String getAccountType();
    

    // Account types stored in the database (constants instead of repeated strings).
    public static final String SAVINGS = "Savings";
    public static final String CURRENT = "Current";
}