package com.exemplo.springinitialsetup.core.model;

import java.util.List;

public class Person {

    private String name;
    private String email;
    private int counter = 0;
    private List<Phone> phones;

    public Person(String name, String email, int counter, List<Phone> phones) {
        this.name = name;
        this.email = email;
        this.counter = counter;
        this.phones = phones;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }
    
    public int getCounter() {
        return counter;
    }

    public List<Phone> getPhones() {
        return phones;
    }
}
