package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PhoneDirectory {
    private Map<String, List<String>> storage = new HashMap<>();

    public void add(String surname, String phoneNumber) {
        if (!storage.containsKey(surname)) {
            storage.put(surname, new ArrayList<>());
        }
        storage.get(surname).add(phoneNumber);
    }

    public List<String> get(String surname) {
        return storage.getOrDefault(surname, new ArrayList<>());
    }
}