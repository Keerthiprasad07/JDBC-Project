package com.Bank.model;

import java.sql.*;
import java.util.Scanner;

public class TransactionDAO {
    Scanner sc = new Scanner(System.in);

    public void fundTransfer() {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.print("Enter Source Account ID: ");
            int srcAcc = sc.nextInt();
            System.out.print("Enter Destination Account ID: ");
            int destAcc = sc.nextInt();
            System.out.print("Enter Amount: ");
            double amt = sc.nextDouble();

            conn.setAutoCommit(false);
            try {
                // Check balance
                PreparedStatement psCheck = conn.prepareStatement("SELECT balance FROM accounts WHERE acc_id=?");
                psCheck.setInt(1, srcAcc);
                ResultSet rs = psCheck.executeQuery();
                if(rs.next() && rs.getDouble("balance") >= amt) {
                    // Deduct from source
                    PreparedStatement ps1 = conn.prepareStatement("UPDATE accounts SET balance = balance - ? WHERE acc_id=?");
                    ps1.setDouble(1, amt);
                    ps1.setInt(2, srcAcc);
                    ps1.executeUpdate();

                    // Add to destination
                    PreparedStatement ps2 = conn.prepareStatement("UPDATE accounts SET balance = balance + ? WHERE acc_id=?");
                    ps2.setDouble(1, amt);
                    ps2.setInt(2, destAcc);
                    ps2.executeUpdate();

                    // Record transactions
                    PreparedStatement ps3 = conn.prepareStatement("INSERT INTO transactions (acc_id, txn_type, amount) VALUES (?, 'Transfer Out', ?)");
                    ps3.setInt(1, srcAcc);
                    ps3.setDouble(2, amt);
                    ps3.executeUpdate();

                    PreparedStatement ps4 = conn.prepareStatement("INSERT INTO transactions (acc_id, txn_type, amount) VALUES (?, 'Transfer In', ?)");
                    ps4.setInt(1, destAcc);
                    ps4.setDouble(2, amt);
                    ps4.executeUpdate();

                    conn.commit();
                    System.out.println("Fund transfer successful!");
                } else {
                    System.out.println("Insufficient balance!");
                    conn.rollback();
                }
            } catch(Exception e) {
                conn.rollback();
                System.out.println("Transfer failed!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewTransactions() {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.print("Enter Account ID: ");
            int accId = sc.nextInt();

            String sql = "SELECT * FROM transactions WHERE acc_id=? ORDER BY txn_date DESC";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, accId);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n--- Transaction History ---");
            while(rs.next()) {
                System.out.println(rs.getInt("txn_id") + " | " + rs.getString("txn_type") + " | " + rs.getDouble("amount") + " | " + rs.getTimestamp("txn_date"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

