package com.exemplo.springinitialsetup.domain.service;

import org.springframework.stereotype.Service;

import com.exemplo.springinitialsetup.domain.model.Person;
import com.exemplo.springinitialsetup.domain.repository.PersonRepository;

@Service
public class PersonService {

    private final PersonRepository repository;

    public PersonService(PersonRepository repository) {
        this.repository = repository;
    }

    public Person findById(Long id) {
        return repository.findPersonById(id)
                .orElseThrow(() -> new IllegalArgumentException("Person not found: " + id));
    }
}
