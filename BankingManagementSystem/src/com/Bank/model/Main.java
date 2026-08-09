package com.Bank.model;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AccountDAO accountDAO = new AccountDAO();
        TransactionDAO transactionDAO = new TransactionDAO();

        int choice;
        do {
            System.out.println("\n===== BANKING MANAGEMENT SYSTEM =====");
            System.out.println("1. Account Creation");
            System.out.println("2. Deposit");
            System.out.println("3. Withdrawal");
            System.out.println("4. Fund Transfer");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch(choice) {
                case 1: accountDAO.createAccount(); break;
                case 2: accountDAO.deposit(); break;
                case 3: accountDAO.withdraw(); break;
                case 4: transactionDAO.fundTransfer(); break;
                case 5: transactionDAO.viewTransactions(); break;
                case 6: System.out.println("Thank you!"); break;
                default: System.out.println("Invalid choice.");
            }
        } while(choice != 6);

        sc.close();
    }
}

