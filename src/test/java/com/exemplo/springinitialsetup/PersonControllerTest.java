package com.exemplo.springinitialsetup;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.test.web.servlet.client.RestTestClient;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
class PersonControllerTest {

	@Autowired
	RestTestClient client;

	@Test
	void shouldReturnPerson() {
		client.get().uri("/api/person/1")
			.exchange()
			.expectStatus().isOk()
			.expectBody()
			.jsonPath("$.name").isEqualTo("John Doe")
			.jsonPath("$.email").isEqualTo("john.doe@example.com");
	}

}
