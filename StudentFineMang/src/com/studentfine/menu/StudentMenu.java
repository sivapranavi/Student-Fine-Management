package com.studentfine.menu;

import java.util.Scanner;
import com.studentfine.model.Student;
import com.studentfine.util.DataStore;

public class StudentMenu {

    public static void show(Student student) {
        Scanner sc = new Scanner(System.in);
        while(true) {
            System.out.println("\n1.View Profile\n2.Edit Profile\n3.View Transactions\n4.View Fund Balance\n5.Exit");
            int ch = sc.nextInt();
            switch(ch) {
                case 1: student.display(); break;
                case 2:
                    System.out.print("New Name & Email: ");
                    student.editProfile(sc.next(),sc.next());
                    break;
                case 3:
                    DataStore.payments.stream()
                            .filter(p->p.getStudentId()==student.getId())
                            .forEach(p->p.display());
                    break;
                case 4:
                    System.out.println("Fund Balance: ₹"+DataStore.fundBalance);
                    break;
                case 5: return;
            }
        }
    }
}