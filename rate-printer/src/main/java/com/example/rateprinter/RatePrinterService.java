package com.example.rateprinter;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class RatePrinterService implements CommandLineRunner {

    @Override
    public void run(String... args) throws Exception {
        RestTemplate restTemplate = new RestTemplate();

        while (true) {
            try {
                RateResponse response = restTemplate.getForObject(
                        "http://localhost:8080/rpc/rate",
                        RateResponse.class
                );

                if (response != null) {
                    System.out.println("Current rate " + response.getPair() + ": " + response.getRate());
                } else {
                    System.out.println("Response is null");
                }
            } catch (Exception e) {
                System.out.println("Error while requesting rate: " + e.getMessage());
            }

            Thread.sleep(5000);
        }
    }
}