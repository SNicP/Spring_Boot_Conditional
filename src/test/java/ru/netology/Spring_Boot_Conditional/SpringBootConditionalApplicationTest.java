package ru.netology.Spring_Boot_Conditional;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.junit.jupiter.api.Assertions.*;

@Testcontainers
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class SpringBootConditionalApplicationTest {
    @Autowired
    TestRestTemplate restTemplate;

    @Container
    private final GenericContainer<?> devApp = new GenericContainer<>("devapp:1.0").
            withExposedPorts(8080);

    @Container
    private final GenericContainer<?> prodApp = new GenericContainer<>("prodapp:1.0").
            withExposedPorts(8080);

    @Test
    void contextLoads() {
        //Given
        String stringExpectedDev = "Current profile is dev";
        String stringExpectedProd = "Current profile is dev";

        //When
        ResponseEntity<String> devAppEntity = restTemplate.getForEntity("http://localhost:"
                + devApp.getMappedPort(8080) + "/profile", String.class);
        String stringActualDev = devAppEntity.getBody();

        ResponseEntity<String> prodAppEntity = restTemplate.getForEntity("http://localhost:"
                + devApp.getMappedPort(8080) + "/profile", String.class);
        String stringActualProd = prodAppEntity.getBody();

        //Then
        assertEquals(stringExpectedDev, stringActualDev);
        assertEquals(stringExpectedProd, stringActualProd);
    }

}