package org.example;

import java.util.HashMap;
import java.util.Map;

public class Bank {
    private Map<String, User> users = new HashMap<>();

    public Bank() {
        // Sample users
        users.put("101", new User("101", "1234", 5000));
        users.put("102", new User("102", "4321", 3000));
    }

    public User authenticate(String userId, String pin) {
        User user = users.get(userId);
        if (user != null && user.validatePin(pin)) {
            return user;
        }
        return null;
    }

    public User getUser(String userId) {
        return users.get(userId);
    }
}
