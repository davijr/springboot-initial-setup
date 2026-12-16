package com.exemplo.springinitialsetup.web.data;

import com.exemplo.springinitialsetup.domain.model.Person;

public record PersonResponse(String name, String email, int counter) {

    public static PersonResponse from(Person person) {
        return new PersonResponse(person.getName(), person.getEmail(), person.getCounter());
    }
    
}
