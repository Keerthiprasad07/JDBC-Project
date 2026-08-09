package com.complaint.model;

import java.sql.*;
import java.util.Scanner;

public class UserDAO {
    Scanner sc = new Scanner(System.in);

    public void addUser() {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Email: ");
            String email = sc.nextLine();
            System.out.print("Enter Phone: ");
            String phone = sc.nextLine();

            String sql = "INSERT INTO users (name, email, phone) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, phone);
            ps.executeUpdate();

            System.out.println("User registered successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

