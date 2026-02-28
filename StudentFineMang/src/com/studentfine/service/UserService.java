package com.studentfine.service;

import com.studentfine.model.*;
import com.studentfine.util.DataStore;

public class UserService {

    public static User login(String email, String password) {
        for(User u : DataStore.users) {
            if(u.getEmail().equals(email) && u.getPassword().equals(password))
                return u;
        }
        return null;
    }

    public static void register(User user) {
        DataStore.users.add(user);
        System.out.println("User Registered Successfully!");
    }
}