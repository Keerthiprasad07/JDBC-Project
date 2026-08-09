package com.complaint.model;

import java.sql.*;
import java.util.Scanner;

public class ComplaintDAO {
    Scanner sc = new Scanner(System.in);

    public void registerComplaint() {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.print("Enter User ID: ");
            int userId = sc.nextInt(); sc.nextLine();
            System.out.print("Enter Complaint Description: ");
            String desc = sc.nextLine();

            String sql = "INSERT INTO complaints (user_id, description, status) VALUES (?, ?, 'Pending')";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);
            ps.setString(2, desc);
            ps.executeUpdate();

            System.out.println("Complaint registered successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void assignOfficer() {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.print("Enter Complaint ID: ");
            int compId = sc.nextInt();
            System.out.print("Enter Officer ID: ");
            int officerId = sc.nextInt();

            String sql = "UPDATE complaints SET officer_id=? WHERE complaint_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, officerId);
            ps.setInt(2, compId);
            ps.executeUpdate();

            System.out.println("Officer assigned successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateStatus() {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.print("Enter Complaint ID: ");
            int compId = sc.nextInt(); sc.nextLine();
            System.out.print("Enter New Status (Pending/In Progress/Resolved): ");
            String status = sc.nextLine();

            String sql = "UPDATE complaints SET status=? WHERE complaint_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, status);
            ps.setInt(2, compId);
            ps.executeUpdate();

            System.out.println("Complaint status updated!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewResolution() {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.print("Enter Complaint ID: ");
            int compId = sc.nextInt();

            String sql = "SELECT c.description, c.status, o.name AS officer_name, o.department " +
                         "FROM complaints c LEFT JOIN officers o ON c.officer_id = o.officer_id " +
                         "WHERE c.complaint_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, compId);
            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                System.out.println("Complaint: " + rs.getString("description"));
                System.out.println("Status: " + rs.getString("status"));
                System.out.println("Officer: " + rs.getString("officer_name") + " (" + rs.getString("department") + ")");
            } else {
                System.out.println("Complaint not found.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
