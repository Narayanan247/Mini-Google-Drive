package com.narayanan247.minigoogledrive;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class MinigoogledriveApplication {

    public static void main(String[] args) {
        SpringApplication.run(MinigoogledriveApplication.class, args);
    }
}
