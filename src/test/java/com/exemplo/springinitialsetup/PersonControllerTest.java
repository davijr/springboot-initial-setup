package com.exemplo.springinitialsetup;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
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

	@Test
	void shouldReturnPersonAsXml() {
		client.get().uri("/api/person/1")
			.accept(MediaType.APPLICATION_XML)
			.exchange()
			.expectStatus().isOk()
			.expectHeader().contentTypeCompatibleWith(MediaType.APPLICATION_XML)
			.expectBody()
			.xpath("/PersonResponse/name").isEqualTo("John Doe");
	}

	@Test
	void shouldReturnPersonAsCsv() {
		client.get().uri("/api/person/1")
			.accept(MediaType.parseMediaType("text/csv"))
			.exchange()
			.expectStatus().isOk()
			.expectHeader().contentTypeCompatibleWith(MediaType.parseMediaType("text/csv"))
			.expectBody(String.class)
			.isEqualTo("name,email\n\"John Doe\",john.doe@example.com\n");
	}

	@Test
	void shouldSearchPersonsWithQueryMethod() {
		client.method(HttpMethod.QUERY).uri("/api/person/search")
			.contentType(MediaType.APPLICATION_JSON)
			.body("{\"name\":\"maria\"}")
			.exchange()
			.expectStatus().isOk()
			.expectBody()
			.jsonPath("$.length()").isEqualTo(1)
			.jsonPath("$[0].name").isEqualTo("Maria Silva")
			.jsonPath("$[0].email").isEqualTo("maria.silva@example.com");
	}

	@Test
	void shouldReturnAllPersonsWhenFilterIsEmpty() {
		client.method(HttpMethod.QUERY).uri("/api/person/search")
			.contentType(MediaType.APPLICATION_JSON)
			.body("{}")
			.exchange()
			.expectStatus().isOk()
			.expectBody()
			.jsonPath("$.length()").isEqualTo(2)
			.jsonPath("$[0].name").isEqualTo("John Doe")
			.jsonPath("$[1].name").isEqualTo("Maria Silva");
	}

	@Test
	void shouldReturnAllPersonsWhenBodyIsMissing() {
		client.method(HttpMethod.QUERY).uri("/api/person/search")
			.exchange()
			.expectStatus().isOk()
			.expectBody()
			.jsonPath("$.length()").isEqualTo(2);
	}

}
