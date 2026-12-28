package com.exemplo.springinitialsetup.resouces;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Repository;

import com.exemplo.springinitialsetup.core.model.Person;
import com.exemplo.springinitialsetup.core.repository.PersonRepository;

@Repository
public class PersonRepositoryImpl implements PersonRepository {

    private final Map<Long, Person> db = new ConcurrentHashMap<>(Map.of(
            1L, new Person("John Doe", "john.doe@example.com", 0, List.of()),
            2L, new Person("Maria Silva", "maria.silva@example.com", 0, List.of())));

    private final AtomicLong sequence = new AtomicLong(db.size());

    @Override
    public Optional<Person> findPersonById(Long id) {
        return Optional.ofNullable(db.get(id));
    }

    @Override
    public List<Person> findAll() {
        return List.copyOf(db.values());
    }

    @Override
    public Long save(Person person) {
        Long id = sequence.incrementAndGet();
        db.put(id, person);
        return id;
    }
}
