package com.exemplo.springinitialsetup.domain.repository;

import java.util.List;
import java.util.Optional;

import com.exemplo.springinitialsetup.domain.model.Person;

public interface PersonRepository {

    Optional<Person> findPersonById(Long id);

    List<Person> findAll();

    /** Salva a pessoa e devolve o id gerado. */
    Long save(Person person);
}
