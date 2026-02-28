package com.studentfine.service;

import com.studentfine.model.*;
import com.studentfine.util.DataStore;
import java.time.LocalDate;

public class PaymentService {

  
    public static void addPayment(int pid, int sid, String type, double amt) {
        Payment p = new Payment(pid, sid, type, amt, LocalDate.now());
        DataStore.payments.add(p);
        FundService.addToFund(amt);
        System.out.println("Payment Added Successfully!");
    }

    
    public static void updatePayment(int pid, double newAmount) {
        for (Payment p : DataStore.payments) {
            if (p.getPaymentId() == pid) {
                FundService.deductFromFund(p.getAmount());
                FundService.addToFund(newAmount);
                System.out.println("Payment Updated!");
                return;
            }
        }
        System.out.println("Payment Not Found!");
    }

    
    public static void deletePayment(int pid) {
        for (Payment p : DataStore.payments) {
            if (p.getPaymentId() == pid) {
                FundService.deductFromFund(p.getAmount());
                DataStore.payments.remove(p);
                System.out.println("Payment Deleted!");
                return;
            }
        }
    }

    
    public static void viewAll() {
        DataStore.payments.forEach(Payment::display);
    }

    
    public static void filterByFineType(String type) {
        DataStore.payments.stream()
                .filter(p -> p.getFineType().equalsIgnoreCase(type))
                .forEach(Payment::display);
    }

    
    public static void filterByStudent(int studentId) {
        DataStore.payments.stream()
                .filter(p -> p.getStudentId() == studentId)
                .forEach(Payment::display);
    }

    
    public static void filterByDate(LocalDate date) {
        DataStore.payments.stream()
                .filter(p -> p.getDate().equals(date))
                .forEach(Payment::display);
    }

    
    public static void filterByTypeWithinDate(String type, LocalDate start, LocalDate end) {
        DataStore.payments.stream()
                .filter(p -> p.getFineType().equalsIgnoreCase(type))
                .filter(p -> !p.getDate().isBefore(start) && !p.getDate().isAfter(end))
                .forEach(Payment::display);
    }
}