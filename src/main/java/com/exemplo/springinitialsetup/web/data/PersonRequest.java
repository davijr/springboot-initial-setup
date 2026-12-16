package com.exemplo.springinitialsetup.web.data;

import com.exemplo.springinitialsetup.core.model.Person;

public record PersonRequest(String name, String email) {

    public Person toPerson() {
        return new Person(name, email, 0);
    }
}
