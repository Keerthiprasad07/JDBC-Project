package com.Bank.model;

import java.sql.*;
import java.util.Scanner;

public class AccountDAO {
    Scanner sc = new Scanner(System.in);

    public void createAccount() {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.print("Enter Customer Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            String sql1 = "INSERT INTO customers (name, email) VALUES (?, ?)";
            PreparedStatement ps1 = conn.prepareStatement(sql1, Statement.RETURN_GENERATED_KEYS);
            ps1.setString(1, name);
            ps1.setString(2, email);
            ps1.executeUpdate();

            ResultSet rs = ps1.getGeneratedKeys();
            if(rs.next()) {
                int custId = rs.getInt(1);
                String sql2 = "INSERT INTO accounts (cust_id, balance) VALUES (?, 0)";
                PreparedStatement ps2 = conn.prepareStatement(sql2);
                ps2.setInt(1, custId);
                ps2.executeUpdate();
                System.out.println("Account created successfully!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deposit() {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.print("Enter Account ID: ");
            int accId = sc.nextInt();
            System.out.print("Enter Amount: ");
            double amt = sc.nextDouble();

            conn.setAutoCommit(false);
            try {
                PreparedStatement ps1 = conn.prepareStatement("UPDATE accounts SET balance = balance + ? WHERE acc_id=?");
                ps1.setDouble(1, amt);
                ps1.setInt(2, accId);
                ps1.executeUpdate();

                PreparedStatement ps2 = conn.prepareStatement("INSERT INTO transactions (acc_id, txn_type, amount) VALUES (?, 'Deposit', ?)");
                ps2.setInt(1, accId);
                ps2.setDouble(2, amt);
                ps2.executeUpdate();

                conn.commit();
                System.out.println("Deposit successful!");
            } catch(Exception e) {
                conn.rollback();
                System.out.println("Deposit failed!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void withdraw() {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.print("Enter Account ID: ");
            int accId = sc.nextInt();
            System.out.print("Enter Amount: ");
            double amt = sc.nextDouble();

            conn.setAutoCommit(false);
            try {
                PreparedStatement psCheck = conn.prepareStatement("SELECT balance FROM accounts WHERE acc_id=?");
                psCheck.setInt(1, accId);
                ResultSet rs = psCheck.executeQuery();
                if(rs.next() && rs.getDouble("balance") >= amt) {
                    PreparedStatement ps1 = conn.prepareStatement("UPDATE accounts SET balance = balance - ? WHERE acc_id=?");
                    ps1.setDouble(1, amt);
                    ps1.setInt(2, accId);
                    ps1.executeUpdate();

                    PreparedStatement ps2 = conn.prepareStatement("INSERT INTO transactions (acc_id, txn_type, amount) VALUES (?, 'Withdrawal', ?)");
                    ps2.setInt(1, accId);
                    ps2.setDouble(2, amt);
                    ps2.executeUpdate();

                    conn.commit();
                    System.out.println("Withdrawal successful!");
                } else {
                    System.out.println("Insufficient balance!");
                    conn.rollback();
                }
            } catch(Exception e) {
                conn.rollback();
                System.out.println("Withdrawal failed!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

