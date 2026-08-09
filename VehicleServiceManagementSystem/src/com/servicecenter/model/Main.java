package com.servicecenter.model;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CustomerDAO customerDAO = new CustomerDAO();
        VehicleDAO vehicleDAO = new VehicleDAO();
        ServiceDAO serviceDAO = new ServiceDAO();

        int choice;
        do {
            System.out.println("\n===== VEHICLE SERVICE CENTER =====");
            System.out.println("1. Customer Registration");
            System.out.println("2. Vehicle Registration");
            System.out.println("3. Service Booking");
            System.out.println("4. Service History");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch(choice) {
                case 1: customerDAO.addCustomer(); break;
                case 2: vehicleDAO.addVehicle(); break;
                case 3: serviceDAO.bookService(); break;
                case 4: serviceDAO.viewServiceHistory(); break;
                case 5: System.out.println("Thank you!"); break;
                default: System.out.println("Invalid choice.");
            }
        } while(choice != 5);

        sc.close();
    }
}

