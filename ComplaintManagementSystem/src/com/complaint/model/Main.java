package com.complaint.model;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UserDAO userDAO = new UserDAO();
        OfficerDAO officerDAO = new OfficerDAO();
        ComplaintDAO complaintDAO = new ComplaintDAO();

        int choice;
        do {
            System.out.println("\n===== COMPLAINT MANAGEMENT SYSTEM =====");
            System.out.println("1. Register User");
            System.out.println("2. Register Officer");
            System.out.println("3. Register Complaint");
            System.out.println("4. Assign Officer");
            System.out.println("5. Update Status");
            System.out.println("6. View Resolution");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch(choice) {
                case 1: userDAO.addUser(); break;
                case 2: officerDAO.addOfficer(); break;
                case 3: complaintDAO.registerComplaint(); break;
                case 4: complaintDAO.assignOfficer(); break;
                case 5: complaintDAO.updateStatus(); break;
                case 6: complaintDAO.viewResolution(); break;
                case 7: System.out.println("Thank you!"); break;
                default: System.out.println("Invalid choice.");
            }
        } while(choice != 7);

        sc.close();
    }
}
