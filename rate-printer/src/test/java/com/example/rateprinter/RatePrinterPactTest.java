package com.example.rateprinter;

import au.com.dius.pact.consumer.MockServer;
import au.com.dius.pact.consumer.dsl.PactDslJsonBody;
import au.com.dius.pact.consumer.dsl.PactDslWithProvider;
import au.com.dius.pact.consumer.junit5.PactConsumerTest;
import au.com.dius.pact.consumer.junit5.PactTestFor;
import au.com.dius.pact.core.model.V4Pact;
import au.com.dius.pact.core.model.annotations.Pact;
import org.junit.jupiter.api.Test;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@PactConsumerTest
@PactTestFor(providerName = "currency-rate-provider")
public class RatePrinterPactTest {

    @Pact(provider = "currency-rate-provider", consumer = "rate-printer")
    public V4Pact pact(PactDslWithProvider builder) {
        PactDslJsonBody body = new PactDslJsonBody()
                .stringValue("pair", "USDRUB")
                .decimalType("rate", 90.15)
                .stringMatcher("instanceId", "[a-z0-9]{8}", "abc12345")
                .integerType("port", 8080);

        return builder
                .given("currency rate exists")
                .uponReceiving("a request for current USDRUB rate")
                .path("/rpc/rate")
                .method("GET")
                .willRespondWith()
                .status(200)
                .headers(Map.of("Content-Type", "application/json"))
                .body(body)
                .toPact(V4Pact.class);
    }

    @Test
    @PactTestFor(pactMethod = "pact")
    void shouldFetchRateFromProvider(MockServer mockServer) {
        RestTemplate restTemplate = new RestTemplate();

        RateResponse response = restTemplate.getForObject(
                mockServer.getUrl() + "/rpc/rate",
                RateResponse.class
        );

        assertNotNull(response);
        assertEquals("USDRUB", response.getPair());
        assertNotNull(response.getInstanceId());
        assertEquals(8080, response.getPort());
    }
}