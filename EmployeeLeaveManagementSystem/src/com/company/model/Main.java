package com.company.model;

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        EmployeeDAO employeeDAO = new EmployeeDAO();
        LeaveRequestDAO leaveRequestDAO = new LeaveRequestDAO();
        LeaveBalanceDAO leaveBalanceDAO = new LeaveBalanceDAO();

        int choice;
        do {
            System.out.println("\n========== EMPLOYEE LEAVE MANAGEMENT ==========");
            System.out.println("1. Employee Management");
            System.out.println("2. Apply Leave");
            System.out.println("3. Approve/Reject Leave");
            System.out.println("4. Leave Balance Tracking");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    int empChoice;
                    do {
                        System.out.println("\n----- Employee Management -----");
                        System.out.println("1. Add Employee");
                        System.out.println("2. View Employees");
                        System.out.println("3. Update Employee");
                        System.out.println("4. Delete Employee");
                        System.out.println("5. Back");
                        System.out.print("Enter your choice: ");
                        empChoice = sc.nextInt();

                        switch (empChoice) {
                            case 1: employeeDAO.addEmployee(); break;
                            case 2: employeeDAO.viewEmployees(); break;
                            case 3: employeeDAO.updateEmployee(); break;
                            case 4: employeeDAO.deleteEmployee(); break;
                            case 5: break;
                            default: System.out.println("Invalid Choice");
                        }
                    } while (empChoice != 5);
                    break;

                case 2:
                    leaveRequestDAO.applyLeave();
                    break;

                case 3:
                    leaveRequestDAO.approveRejectLeave();
                    break;

                case 4:
                    leaveBalanceDAO.viewLeaveBalance();
                    break;

                case 5:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }
        } while (choice != 5);

        sc.close();
    }
}

