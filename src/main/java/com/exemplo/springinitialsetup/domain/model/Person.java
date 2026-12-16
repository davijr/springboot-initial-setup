package com.exemplo.springinitialsetup.domain.model;

public class Person {

    private String name;
    private String email;
    private int counter = 0;

    public Person(String name, String email, int counter) {
        this.name = name;
        this.email = email;
        this.counter = counter;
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
}
