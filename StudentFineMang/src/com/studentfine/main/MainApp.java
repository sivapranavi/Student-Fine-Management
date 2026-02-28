package com.studentfine.main;

import java.util.Scanner;
import com.studentfine.model.*;
import com.studentfine.service.UserService;
import com.studentfine.menu.*;

public class MainApp {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== STUDENT FINE MANAGEMENT =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    registerUser();
                    break;

                case 2:
                    loginUser();
                    break;

                case 3:
                    System.exit(0);
            }
        }
    }

    static void registerUser() {

        System.out.println("\nChoose Role:");
        System.out.println("1.Admin");
        System.out.println("2.Cashier");
        System.out.println("3.Student");

        int roleChoice = sc.nextInt();

        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        System.out.print("Enter Name: ");
        String name = sc.next();
        System.out.print("Enter Email: ");
        String email = sc.next();
        System.out.print("Enter Password: ");
        String password = sc.next();

        switch (roleChoice) {

            case 1:
                UserService.register(new Admin(id, name, email, password));
                break;

            case 2:
                UserService.register(new Cashier(id, name, email, password));
                break;

            case 3:
                System.out.print("Enter Department: ");
                String dept = sc.next();
                UserService.register(new Student(id, name, email, password, dept));
                break;
        }
    }

    static void loginUser() {

        System.out.print("Enter Email: ");
        String email = sc.next();
        System.out.print("Enter Password: ");
        String password = sc.next();

        User user = UserService.login(email, password);

        if (user == null) {
            System.out.println("Invalid Credentials!");
            return;
        }

        System.out.println("Login Successful! Role: " + user.getRole());

        switch (user.getRole()) {

            case "ADMIN":
                AdminMenu.show();
                break;

            case "CASHIER":
                CashierMenu.show();
                break;

            case "STUDENT":
                StudentMenu.show((Student) user);
                break;
        }
    }
}