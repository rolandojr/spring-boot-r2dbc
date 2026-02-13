package org.example.springbootr2dbc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SpringBootR2dbcApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringBootR2dbcApplication.class, args);
    }

}
