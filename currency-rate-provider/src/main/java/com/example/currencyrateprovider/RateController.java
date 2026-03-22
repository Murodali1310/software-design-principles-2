package com.example.currencyrateprovider;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

@RestController
public class RateController {

    private final String instanceId = UUID.randomUUID().toString().substring(0, 8);

    @Value("${server.port}")
    private int port;

    @GetMapping("/rpc/rate")
    public RateResponse getRate() {
        double baseRate = 90.0;
        double randomDelta = ThreadLocalRandom.current().nextDouble(-2.0, 2.0);
        double rate = Math.round((baseRate + randomDelta) * 100.0) / 100.0;

        return new RateResponse("USDRUB", rate, instanceId, port);
    }
}