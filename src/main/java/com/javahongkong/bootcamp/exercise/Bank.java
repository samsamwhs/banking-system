package com.javahongkong.bootcamp.exercise;

import java.util.LinkedHashMap;

public class Bank implements BankInterface {
  private static long accountNumberCounter = 0L;
  private LinkedHashMap<Long, Account> accounts; // object reference

  public Bank() {
    // complete the function
    this.accounts = new LinkedHashMap<>();
  }

  public synchronized static Long getAccountNumber() {
    return ++accountNumberCounter;
  }

  public Account getAccount(Long accountNumber) {
    // complete the function
    return this.accounts.get(accountNumber);
  }

  public Long openCommercialAccount(Company company, int pin,
      double startingDeposit) {
    // complete the function
    long accountNumber = Bank.getAccountNumber();
    Account commercialAccount =
        new CommercialAccount(company, accountNumber, pin, startingDeposit);
    this.accounts.put(accountNumber, commercialAccount);
    return accountNumber;
  }

  public Long openConsumerAccount(Person person, int pin,
      double startingDeposit) {
    // complete the function
    long accountNumber = Bank.getAccountNumber();
    Account personAccount =
        new ConsumerAccount(person, accountNumber, pin, startingDeposit);
    this.accounts.put(accountNumber, personAccount);
    return accountNumber;
  }

  public boolean authenticateUser(Long accountNumber, int pin) {
    // complete the function
    return this.getAccount(accountNumber).validatePin(pin);
  }

  public double getBalance(Long accountNumber) {
    // complete the function
    return this.getAccount(accountNumber).getBalance();
  }

  public void credit(Long accountNumber, double amount) {
    // complete the function
    this.getAccount(accountNumber).creditAccount(amount);
  }

  public boolean debit(Long accountNumber, double amount) {
    // complete the function
    return this.getAccount(accountNumber).debitAccount(amount);
  }
}
