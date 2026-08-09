package com.complaint.model;

import java.sql.*;
import java.util.Scanner;

public class OfficerDAO {
    Scanner sc = new Scanner(System.in);

    public void addOfficer() {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.print("Enter Officer Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Department: ");
            String dept = sc.nextLine();

            String sql = "INSERT INTO officers (name, department) VALUES (?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, dept);
            ps.executeUpdate();

            System.out.println("Officer added successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

