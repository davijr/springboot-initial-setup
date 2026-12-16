package com.exemplo.springinitialsetup.cucumber;

import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.test.context.ActiveProfiles;

import io.cucumber.spring.CucumberContextConfiguration;

/**
 * Sobe a aplicação inteira, numa porta aleatória, para os cenários Cucumber.
 * O profile "cucumber" faz este contexto ser separado do contexto dos testes JUnit.
 * Assim, os dados salvos pelos cenários não afetam os outros testes.
 */
@CucumberContextConfiguration
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
@ActiveProfiles("cucumber")
public class CucumberSpringConfiguration {
}
