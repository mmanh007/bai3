package org.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BankAccount {

    private static final Logger logger =
            LoggerFactory.getLogger(BankAccount.class);

    private int balance;

    public void deposit(double amount) {
        if (amount <= 0) {
            logger.error("Invalid deposit amount: {}", amount);
            throw new IllegalArgumentException("Amount must be positive");
        }
        balance += amount;
        logger.info("Depositing amount: {}", amount);
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            logger.error("Invalid withdraw amount: {}", amount);
            throw new IllegalArgumentException("Amount must be positive");
        }

        if (amount > balance) {
            logger.warn("Attempt to withdraw {} but balance is {}", amount, balance);
            throw new IllegalArgumentException("Insufficient balance");
        }

        balance -= amount;
        logger.info("Withdraw successful: {}", balance);
    }

    public int getBalance() {
        return balance;
    }
}