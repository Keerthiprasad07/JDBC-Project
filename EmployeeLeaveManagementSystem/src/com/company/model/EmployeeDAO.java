package com.company.model;

import java.sql.*;
import java.util.Scanner;

public class EmployeeDAO {
    Scanner sc = new Scanner(System.in);

    public void addEmployee() {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Department: ");
            String dept = sc.nextLine();
            System.out.print("Enter Email: ");
            String email = sc.nextLine();
            System.out.print("Enter Phone: ");
            String phone = sc.nextLine();

            String sql = "INSERT INTO employees (emp_name, department, email, phone) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, name);
            ps.setString(2, dept);
            ps.setString(3, email);
            ps.setString(4, phone);
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if(rs.next()) {
                int empId = rs.getInt(1);
                String sql2 = "INSERT INTO leave_balance (emp_id, total_leave, used_leave, remaining_leave) VALUES (?, 20, 0, 20)";
                PreparedStatement ps2 = conn.prepareStatement(sql2);
                ps2.setInt(1, empId);
                ps2.executeUpdate();
            }

            System.out.println("Employee added successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewEmployees() {
        try (Connection conn = DBConnection.getConnection()) {
            ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM employees");
            while (rs.next()) {
                System.out.println(rs.getInt("emp_id") + " | " + rs.getString("emp_name") + " | " + rs.getString("department") + " | " + rs.getString("email") + " | " + rs.getString("phone"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateEmployee() {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt(); sc.nextLine();
            System.out.print("Enter New Department: ");
            String dept = sc.nextLine();

            String sql = "UPDATE employees SET department=? WHERE emp_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, dept);
            ps.setInt(2, id);
            ps.executeUpdate();

            System.out.println("Employee updated successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteEmployee() {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();

            String sql = "DELETE FROM employees WHERE emp_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Employee deleted successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
