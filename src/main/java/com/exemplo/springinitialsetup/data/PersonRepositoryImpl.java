package com.exemplo.springinitialsetup.data;

import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.exemplo.springinitialsetup.domain.model.Person;
import com.exemplo.springinitialsetup.domain.repository.PersonRepository;

@Repository
public class PersonRepositoryImpl implements PersonRepository {

    private final Map<Long, Person> db = Map.of(
            1L, new Person("John Doe", "john.doe@example.com"),
            2L, new Person("Maria Silva", "maria.silva@example.com"));

    @Override
    public Optional<Person> findPersonById(Long id) {
        return Optional.ofNullable(db.get(id));
    }
}
