package com.servicecenter.model;

import java.sql.*;
import java.util.Scanner;

public class ServiceDAO {
    Scanner sc = new Scanner(System.in);

    public void bookService() {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.print("Enter Vehicle ID: ");
            int vehicleId = sc.nextInt(); sc.nextLine();
            System.out.print("Enter Service Description: ");
            String desc = sc.nextLine();
            System.out.print("Enter Cost: ");
            double cost = sc.nextDouble();

            String sql = "INSERT INTO service_records (vehicle_id, service_date, description, cost) VALUES (?, CURDATE(), ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, vehicleId);
            ps.setString(2, desc);
            ps.setDouble(3, cost);
            ps.executeUpdate();

            System.out.println("Service booked successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewServiceHistory() {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.print("Enter Customer ID: ");
            int custId = sc.nextInt();

            String sql = "SELECT c.name, v.reg_no, v.model, s.service_date, s.description, s.cost " +
                         "FROM customers c JOIN vehicles v ON c.cust_id = v.cust_id " +
                         "JOIN service_records s ON v.vehicle_id = s.vehicle_id " +
                         "WHERE c.cust_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, custId);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n--- Service History ---");
            while(rs.next()) {
                System.out.println("Customer: " + rs.getString("name") +
                                   " | Vehicle: " + rs.getString("reg_no") + " (" + rs.getString("model") + ")" +
                                   " | Date: " + rs.getDate("service_date") +
                                   " | Desc: " + rs.getString("description") +
                                   " | Cost: " + rs.getDouble("cost"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
