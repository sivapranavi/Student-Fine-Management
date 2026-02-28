package com.studentfine.service;

import com.studentfine.util.DataStore;

public class FundService {

    
    public static void addToFund(double amount) {
        DataStore.fundBalance += amount;
    }

    
    public static void deductFromFund(double amount) {
        DataStore.fundBalance -= amount;
    }

   
    public static double getFundBalance() {
        return DataStore.fundBalance;
    }

    
    public static void displayFundBalance() {
        System.out.println("Current Fund Balance: ₹" + DataStore.fundBalance);
    }
}