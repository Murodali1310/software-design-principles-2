package com.example.rateprinter;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class RatePrinterService implements CommandLineRunner {

    private final RestTemplate restTemplate;

    public RatePrinterService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public void run(String... args) throws Exception {
        while (true) {
            try {
                RateResponse response = restTemplate.getForObject(
                        "http://currency-rate-provider/rpc/rate",
                        RateResponse.class
                );

                if (response != null) {
                    System.out.println(
                            "Current rate " + response.getPair()
                                    + ": " + response.getRate()
                                    + " | instanceId=" + response.getInstanceId()
                                    + " | port=" + response.getPort()
                    );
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