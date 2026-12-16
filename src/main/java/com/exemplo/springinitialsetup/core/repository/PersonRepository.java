package com.exemplo.springinitialsetup.core.repository;

import java.util.List;
import java.util.Optional;

import com.exemplo.springinitialsetup.core.model.Person;

public interface PersonRepository {

    Optional<Person> findPersonById(Long id);

    List<Person> findAll();

    /** Salva a pessoa e devolve o id gerado. */
    Long save(Person person);
}
