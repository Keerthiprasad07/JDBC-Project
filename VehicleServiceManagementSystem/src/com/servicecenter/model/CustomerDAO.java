package com.servicecenter.model;

import java.sql.*;
import java.util.Scanner;

public class CustomerDAO {
    Scanner sc = new Scanner(System.in);

    public void addCustomer() {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Phone: ");
            String phone = sc.nextLine();
            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            String sql = "INSERT INTO customers (name, phone, email) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setString(3, email);
            ps.executeUpdate();

            System.out.println("Customer registered successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

