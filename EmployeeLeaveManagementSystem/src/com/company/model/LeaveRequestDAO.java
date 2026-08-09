package com.company.model;

import java.sql.*;
import java.util.Scanner;

public class LeaveRequestDAO {
    Scanner sc = new Scanner(System.in);

    public void applyLeave() {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.print("Enter Employee ID: ");
            int empId = sc.nextInt(); sc.nextLine();
            System.out.print("Enter Start Date (YYYY-MM-DD): ");
            String start = sc.nextLine();
            System.out.print("Enter End Date (YYYY-MM-DD): ");
            String end = sc.nextLine();
            System.out.print("Enter Reason: ");
            String reason = sc.nextLine();

            String sql = "INSERT INTO leave_requests (emp_id, leave_from, leave_to, no_of_days, reason, status) VALUES (?, ?, ?, DATEDIFF(?, ?)+1, ?, 'Pending')";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, empId);
            ps.setDate(2, java.sql.Date.valueOf(start));
            ps.setDate(3, java.sql.Date.valueOf(end));
            ps.setDate(4, java.sql.Date.valueOf(end));
            ps.setDate(5, java.sql.Date.valueOf(start));
            ps.setString(6, reason);
            ps.executeUpdate();

            System.out.println("Leave request submitted!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void approveRejectLeave() {
        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            System.out.print("Enter Request ID: ");
            int reqId = sc.nextInt(); sc.nextLine();
            System.out.print("Approve or Reject? ");
            String status = sc.nextLine();

            PreparedStatement ps1 = conn.prepareStatement("UPDATE leave_requests SET status=? WHERE request_id=?");
            ps1.setString(1, status);
            ps1.setInt(2, reqId);
            ps1.executeUpdate();

            if(status.equalsIgnoreCase("Approve")) {
                PreparedStatement ps2 = conn.prepareStatement("SELECT emp_id, no_of_days FROM leave_requests WHERE request_id=?");
                ps2.setInt(1, reqId);
                ResultSet rs = ps2.executeQuery();
                if(rs.next()) {
                    int empId = rs.getInt("emp_id");
                    int days = rs.getInt("no_of_days");

                    PreparedStatement ps3 = conn.prepareStatement("UPDATE leave_balance SET used_leave = used_leave + ?, remaining_leave = remaining_leave - ? WHERE emp_id=?");
                    ps3.setInt(1, days);
                    ps3.setInt(2, days);
                    ps3.setInt(3, empId);
                    ps3.executeUpdate();
                }
            }
            conn.commit();
            System.out.println("Leave request updated!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

