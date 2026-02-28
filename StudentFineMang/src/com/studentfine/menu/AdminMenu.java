package com.studentfine.menu;

import java.util.Scanner;
import java.time.LocalDate;
import com.studentfine.service.PaymentService;

public class AdminMenu {

    static Scanner sc = new Scanner(System.in);

    public static void show() {

        while (true) {

            System.out.println("\n===== ADMIN MENU =====");
            System.out.println("1. View All Payments");
            System.out.println("2. Filter By Fine Type");
            System.out.println("3. Filter By Student");
            System.out.println("4. Filter By Date");
            System.out.println("5. Filter Type Within Date Range");
            System.out.println("6. Add Payment");
            System.out.println("7. Update Payment");
            System.out.println("8. Delete Payment");
            System.out.println("9. Exit");
            System.out.print("Choose: ");

            int ch;

            try {
                ch = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input! Enter numbers only.");
                continue;
            }

            try {

                switch (ch) {

                    case 1:
                        PaymentService.viewAll();
                        break;

                    case 2:
                        System.out.print("Enter Fine Type: ");
                        String type = sc.nextLine();
                        PaymentService.filterByFineType(type);
                        break;

                    case 3:
                        System.out.print("Enter Student ID: ");
                        int sid = Integer.parseInt(sc.nextLine());
                        PaymentService.filterByStudent(sid);
                        break;

                    case 4:
                        System.out.print("Enter Date (YYYY-MM-DD): ");
                        LocalDate date = LocalDate.parse(sc.nextLine());
                        PaymentService.filterByDate(date);
                        break;

                    case 5:
                        System.out.print("Enter Fine Type: ");
                        String ftype = sc.nextLine();
                        System.out.print("Start Date (YYYY-MM-DD): ");
                        LocalDate start = LocalDate.parse(sc.nextLine());
                        System.out.print("End Date (YYYY-MM-DD): ");
                        LocalDate end = LocalDate.parse(sc.nextLine());
                        PaymentService.filterByTypeWithinDate(ftype, start, end);
                        break;

                    case 6:
                        System.out.print("Enter Payment ID: ");
                        int pid = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Student ID: ");
                        int studentId = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Fine Type: ");
                        String fineType = sc.nextLine();

                        System.out.print("Enter Amount: ");
                        double amt = Double.parseDouble(sc.nextLine());

                        PaymentService.addPayment(pid, studentId, fineType, amt);
                        break;

                    case 7:
                        System.out.print("Enter Payment ID: ");
                        int upid = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter New Amount: ");
                        double newAmt = Double.parseDouble(sc.nextLine());

                        PaymentService.updatePayment(upid, newAmt);
                        break;

                    case 8:
                        System.out.print("Enter Payment ID: ");
                        int delid = Integer.parseInt(sc.nextLine());
                        PaymentService.deletePayment(delid);
                        break;

                    case 9:
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (Exception e) {
                System.out.println("Invalid format! Please try again.");
            }
        }
    }
}