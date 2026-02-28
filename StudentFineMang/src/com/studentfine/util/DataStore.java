package com.studentfine.util;

import java.util.*;
import com.studentfine.model.*;

public class DataStore {
    public static List<User> users = new ArrayList<>();
    public static List<Payment> payments = new ArrayList<>();
    public static double fundBalance = 0;

    static {
        users.add(new Admin(1,"Admin","admin@gmail.com","123"));
        users.add(new Cashier(2,"Cashier","cashier@gmail.com","123"));
        users.add(new Student(3,"Krithi","student@gmail.com","123","CSE"));
    }
}