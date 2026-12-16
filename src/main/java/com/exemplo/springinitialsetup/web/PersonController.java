package com.exemplo.springinitialsetup.web;

import java.net.URI;
import java.time.LocalDateTime;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import com.exemplo.springinitialsetup.core.model.Person;
import com.exemplo.springinitialsetup.core.service.PersonService;
import com.exemplo.springinitialsetup.infra.adpters.CsvHttpMessageConverter;
import com.exemplo.springinitialsetup.web.data.PersonRequest;
import com.exemplo.springinitialsetup.web.data.PersonResponse;

@RestController
@RequestMapping("/api")
public class PersonController {

    private final PersonService service;

    public PersonController(PersonService service) {
        this.service = service;
    }

    @GetMapping(
        path = "/person/{id}",
        produces = {
            MediaType.APPLICATION_JSON_VALUE,
            MediaType.APPLICATION_XML_VALUE,
            CsvHttpMessageConverter.TEXT_CSV_VALUE
        }
    )
    public PersonResponse getPerson(@PathVariable Long id) {
        return PersonResponse.from(service.findById(id));
    }

    @PostMapping(path = "/person", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<PersonResponse> createPerson(@RequestBody PersonRequest request,
                                                       UriComponentsBuilder uriBuilder) {
        Person person = request.toPerson();
        Long id = service.create(person);
        URI location = uriBuilder.path("/api/person/{id}").buildAndExpand(id).toUri();
        return ResponseEntity.created(location).body(PersonResponse.from(person));
    }

    @GetMapping()
    public LocalDateTime getExemple() {
        return LocalDateTime.now();
    }

}
