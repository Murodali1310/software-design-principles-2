package com.example.rateprinter;

import jakarta.annotation.PreDestroy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class RatePrinterService implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(RatePrinterService.class);

    private final RestTemplate restTemplate;
    private volatile boolean running = true;

    public RatePrinterService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public void run(String... args) {
        while (running && !Thread.currentThread().isInterrupted()) {
            try {
                RateResponse response = restTemplate.getForObject(
                        "http://currency-rate-provider/rpc/rate",
                        RateResponse.class
                );

                if (response != null) {
                    log.info(
                            "Current rate USDRUB: {} | instanceId={} | port={}",
                            response.getRate(),
                            response.getInstanceId(),
                            response.getPort()
                    );
                }
            } catch (Exception e) {
                log.warn("Request failed: {}", e.getMessage());
            }

            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                running = false;
            }
        }

        log.info("RatePrinterService stopped gracefully");
    }

    @PreDestroy
    public void shutdown() {
        log.info("Shutdown signal received, stopping RatePrinterService...");
        running = false;
    }
}