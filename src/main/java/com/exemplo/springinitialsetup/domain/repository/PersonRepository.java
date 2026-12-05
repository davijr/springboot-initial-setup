package com.exemplo.springinitialsetup.domain.repository;

import java.util.Optional;

import com.exemplo.springinitialsetup.domain.model.Person;

public interface PersonRepository {

    Optional<Person> findPersonById(Long id);
}
