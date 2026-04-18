package com.example.currencyrateprovider;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupVersionLogger implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(StartupVersionLogger.class);

    @Override
    public void run(org.springframework.boot.ApplicationArguments args) {
        String version = getClass().getPackage().getImplementationVersion();
        if (version == null) {
            version = "dev";
        }

        log.info("APPLICATION STARTED: name=currency-rate-provider, version={}", version);
    }
}