package com.exemplo.springinitialsetup.cucumber.steps;

import static org.assertj.core.api.Assertions.assertThat;

import java.net.URI;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.client.EntityExchangeResult;
import org.springframework.test.web.servlet.client.RestTestClient;

import com.exemplo.springinitialsetup.web.data.PersonRequest;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

/**
 * Person steps. Cucumber creates a new instance of this class for each scenario,
 * so the fields below hold the state of a single scenario.
 */
public class PersonSteps {

    @Autowired
    private RestTestClient client;

    private PersonRequest person;
    private EntityExchangeResult<String> response;

    @Given("the data of a new person:")
    public void theDataOfANewPerson(Map<String, String> data) {
        person = new PersonRequest(data.get("name"), data.get("email"));
    }

    @When("I save the person")
    public void iSaveThePerson() {
        response = client.post().uri("/api/person")
                .contentType(MediaType.APPLICATION_JSON)
                .body(person)
                .exchange()
                .expectBody(String.class)
                .returnResult();
    }

    @Then("the response status should be {int}")
    public void theResponseStatusShouldBe(int status) {
        assertThat(response.getStatus()).isEqualTo(HttpStatus.valueOf(status));
    }

    @Then("the saved person should be found at the returned location")
    public void theSavedPersonShouldBeFoundAtTheReturnedLocation() {
        URI location = response.getResponseHeaders().getLocation();
        assertThat(location).as("Location header").isNotNull();

        client.get().uri(location)
                .accept(MediaType.APPLICATION_JSON)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.name").isEqualTo(person.name())
                .jsonPath("$.email").isEqualTo(person.email());
    }
}
