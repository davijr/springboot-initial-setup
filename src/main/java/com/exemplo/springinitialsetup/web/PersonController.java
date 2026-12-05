package com.exemplo.springinitialsetup.web;

import java.time.LocalDateTime;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.exemplo.springinitialsetup.domain.service.PersonService;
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
        produces = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE }
    )
    public PersonResponse getPerson(@PathVariable Long id) {
        return PersonResponse.from(service.findById(id));
    }

    @GetMapping()
    public LocalDateTime getExemple() {
        return LocalDateTime.now();
    }

}
