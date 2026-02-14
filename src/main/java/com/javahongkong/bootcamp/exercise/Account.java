package com.javahongkong.bootcamp.exercise;

import java.math.BigDecimal;

public abstract class Account {
  private AccountHolder accountHolder;
  private Long accountNumber;
  private int pin;
  private double balance;

  protected Account(AccountHolder accountHolder, Long accountNumber, int pin,
      double startingDeposit) {
    // complete the constructor
    this.accountHolder = accountHolder;
    this.accountNumber = accountNumber;
    this.pin = pin;
    this.balance = startingDeposit;
  }

  public AccountHolder getAccountHolder() {
    // complete the function
    return this.accountHolder;
  }

  public boolean validatePin(int attemptedPin) {
    // complete the function
    return this.pin == attemptedPin;
  }

  public double getBalance() {
    // complete the function
    return this.balance;
  }

  // TBC.
  public int getPin() {
    // complete the function
    return this.pin;
  }

  public Long getAccountNumber() {
    // complete the function
    return this.accountNumber;
  }

  public void creditAccount(double amount) {
    // complete the function
    if (amount <= 0)
      return;
    this.balance = BigDecimal.valueOf(this.balance) //
        .add(BigDecimal.valueOf(amount)) //
        .doubleValue();
  }

  public boolean debitAccount(double amount) {
    // complete the function
    if (this.balance < amount)
      return false;
    this.balance = BigDecimal.valueOf(this.balance) //
        .subtract(BigDecimal.valueOf(amount)) //
        .doubleValue();
    return true;
  }
}
