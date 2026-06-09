package org.example.dashboard;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.enterprise.context.SessionScoped;
import javax.inject.Named;
import java.io.Serializable;
import java.util.List;
import java.util.ArrayList;


@Named("userDashboardBean")
@SessionScoped
public class UserDashboardBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private static final Logger logger = LogManager.getLogger(UserDashboardBean.class);

    public UserDashboardBean() {
        logger.info(">>> CDI WORKS: UserDashboardBean created <<<\n"+">>>>>>>>>>>>>>>>>>>>>>>>>>> DashboardBean initialized  <<<<<<<<<<<<<<<<<<<<<<<");
    }

    private String message = " User Dashboard";

    public String getMessage() {
        logger.info("<<<<<<<<<<<<<<<<<<<<<<< UserDashboardBean accessed >>>>>>>>>>>>>>>>>>>>>>>>>>>");
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String refresh() {
        logger.info("<<<<<<<<<<<<<<<<<<<<<<< UserDashboardBean ");
        message = "Refreshed at " + System.currentTimeMillis();
        return null;
    }

    private double amount;
    private double balance = 0.0;

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    private double deposit;
    public double getDeposit() {
        return deposit;
    }

    public void setDeposit(double deposit) {
        this.deposit = deposit;
    }
    public String deposit() {
        balance += amount;
        transactions.add(new Transaction("Deposit", amount));
        message = "Deposited: " + amount + ". New balance: " + balance;
        return null;
    }

    public double getBalance() {
        return balance;
    }

    public String withdraw() {
        if (amount <= balance) {
            balance -= amount;
            transactions.add(new Transaction("Withdraw", amount));
            message = "Withdrew: " + amount + ". New balance: " + balance;
        } else {
            message = "Insufficient funds! Current balance: " + balance;
        }
        return null;
    }

    private List<Transaction> transactions = new ArrayList<>();

    public List<Transaction> getTransactions() {
        return transactions;
    }


}

