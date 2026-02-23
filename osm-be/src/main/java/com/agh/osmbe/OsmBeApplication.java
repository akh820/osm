package com.agh.osmbe;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class OsmBeApplication {

    public static void main(String[] args) {
        SpringApplication.run(OsmBeApplication.class, args);
    }

}
