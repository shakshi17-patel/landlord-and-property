package DAO;

import java.util.Scanner;

import Model.Landlord;
import Model.Property;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Login login = new Login();

        System.out.println("---- Landlord Property Management System ----");
        System.out.print("Enter Username: ");
        String u = sc.next();
        System.out.print("Enter Password: ");
        String p = sc.next();

        if (!login.login(u, p)) {
            System.out.println("Invalid login! Exiting...");
            return;
        }

        System.out.println("\nLogin Successful!");

        LandlordDAO landlordDAO = new LandlordDAO();
        PropertyDAO propertyDAO = new PropertyDAO();

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Add Landlord");
            System.out.println("2. View All Landlords");
            System.out.println("3. Add Property");
            System.out.println("4. View All Properties");
            System.out.println("0. Exit");
            System.out.print("Choice: ");

            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    sc.nextLine();
                    System.out.print("Landlord Name: ");
                    String name = sc.nextLine();
                    System.out.print("Phone: ");
                    String phone = sc.next();
                    landlordDAO.addLandlord(new Landlord(0, name, phone));
                    break;

                case 2:
                    landlordDAO.listLandlords();
                    break;

                case 3:
                    System.out.print("Landlord ID: ");
                    int lid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Property Address: ");
                    String address = sc.nextLine();
                    System.out.print("Type: ");
                    String type = sc.next();
                    System.out.print("Rent: ");
                    double rent = sc.nextDouble();
                    System.out.print("Status (Vacant/Occupied): ");
                    String status = sc.next();
                    propertyDAO.addProperty(new Property(0, lid, address, type, rent, status));
                    break;

                case 4:
                    propertyDAO.listProperties();
                    break;

                case 0:
                    System.out.println("System Closed.");
                    return;
            }
        }
    }
}
