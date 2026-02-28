package com.studentfine.menu;

import java.util.Scanner;
import com.studentfine.service.PaymentService;

public class CashierMenu {

    public static void show() {
        Scanner sc = new Scanner(System.in);
        while(true) {
            System.out.println("\n1.Add\n2.Update\n3.Delete\n4.Exit");
            int ch = sc.nextInt();
            switch(ch) {
                case 1:
                    System.out.print("Enter PaymentId StudentId Type Amount: ");
                    PaymentService.addPayment(sc.nextInt(),sc.nextInt(),sc.next(),sc.nextDouble());
                    break;
                case 2:
                    System.out.print("Enter PaymentId & New Amount: ");
                    PaymentService.updatePayment(sc.nextInt(),sc.nextDouble());
                    break;
                case 3:
                    System.out.print("Enter PaymentId: ");
                    PaymentService.deletePayment(sc.nextInt());
                    break;
                case 4: return;
            }
        }
    }
}