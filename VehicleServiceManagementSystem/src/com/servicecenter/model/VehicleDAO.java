package com.servicecenter.model;

import java.sql.*;
import java.util.Scanner;

public class VehicleDAO {
    Scanner sc = new Scanner(System.in);

    public void addVehicle() {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.print("Enter Customer ID: ");
            int custId = sc.nextInt(); sc.nextLine();
            System.out.print("Enter Vehicle Reg No: ");
            String regNo = sc.nextLine();
            System.out.print("Enter Model: ");
            String model = sc.nextLine();

            String sql = "INSERT INTO vehicles (cust_id, reg_no, model) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, custId);
            ps.setString(2, regNo);
            ps.setString(3, model);
            ps.executeUpdate();

            System.out.println("Vehicle registered successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

