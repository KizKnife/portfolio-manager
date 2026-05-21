package com.pluralsight;

import com.pluralsight.finance.BankAccount;
import com.pluralsight.finance.Portfolio;
import com.pluralsight.finance.Valuable;

import java.util.ArrayList;

public class FinanceApplication {
    public static void main(String[] args) {
        ArrayList<Valuable> assets = new ArrayList<>();

        assets.add(new BankAccount("Pam", "123", 12500));
        assets.add(new BankAccount("Gary", "456", 1500));

        Portfolio portfolio = new Portfolio("My Portfolio", "Kiz", assets);

        BankAccount account1 = new BankAccount("Pam", "123", 12500);
        BankAccount account2 = new BankAccount("Gary", "456", 1500);

        System.out.printf("Account 1 Balance: $%.2f%n", account1.getValue());
        System.out.printf("Account 2 Balance: $%.2f%n", account2.getValue());

        // try to deposit money into both accounts
        account1.deposit(100);
        account2.deposit(100);

        System.out.printf("Account 1 Balance: $%.2f%n", account1.getValue());
        System.out.printf("Account 2 Balance: $%.2f%n", account2.getValue());

        System.out.printf("Most valuable: $%.2f%n", portfolio.getMostValuable());
        System.out.printf("Least valuable: $%.2f%n", portfolio.getLeastValuable());
    }
}
