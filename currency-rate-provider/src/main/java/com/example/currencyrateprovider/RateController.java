package com.example.currencyrateprovider;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.ThreadLocalRandom;

@RestController
public class RateController {

    @GetMapping("/rpc/rate")
    public RateResponse getRate() {
        double baseRate = 90.0;
        double randomDelta = ThreadLocalRandom.current().nextDouble(-2.0, 2.0);
        double rate = Math.round((baseRate + randomDelta) * 100.0) / 100.0;

        return new RateResponse("USDRUB", rate);
    }
}