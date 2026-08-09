package com.company.model;

import java.sql.*;
import java.util.Scanner;

public class LeaveBalanceDAO {
    Scanner sc = new Scanner(System.in);

    // View leave balance for an employee
    public void viewLeaveBalance() {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.print("Enter Employee ID: ");
            int empId = sc.nextInt();

            String sql = "SELECT total_leave, used_leave, remaining_leave FROM leave_balance WHERE emp_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                System.out.println("Total Leave: " + rs.getInt("total_leave"));
                System.out.println("Used Leave: " + rs.getInt("used_leave"));
                System.out.println("Remaining Leave: " + rs.getInt("remaining_leave"));
            } else {
                System.out.println("No leave balance found for Employee ID: " + empId);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Reset leave balance (optional utility)
    public void resetLeaveBalance() {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.print("Enter Employee ID: ");
            int empId = sc.nextInt();

            String sql = "UPDATE leave_balance SET used_leave=0, remaining_leave=total_leave WHERE emp_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, empId);
            int rows = ps.executeUpdate();

            if(rows > 0) {
                System.out.println("Leave balance reset successfully!");
            } else {
                System.out.println("Employee not found.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Show all employees' leave balances
    public void viewAllBalances() {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT e.emp_id, e.emp_name, lb.total_leave, lb.used_leave, lb.remaining_leave " +
                         "FROM employees e JOIN leave_balance lb ON e.emp_id = lb.emp_id";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            System.out.println("\n--- Leave Balances ---");
            while(rs.next()) {
                System.out.println("ID: " + rs.getInt("emp_id") +
                                   " | Name: " + rs.getString("emp_name") +
                                   " | Total: " + rs.getInt("total_leave") +
                                   " | Used: " + rs.getInt("used_leave") +
                                   " | Remaining: " + rs.getInt("remaining_leave"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
