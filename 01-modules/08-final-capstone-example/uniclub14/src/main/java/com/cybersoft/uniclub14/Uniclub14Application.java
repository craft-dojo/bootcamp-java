package com.cybersoft.uniclub14;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@EnableCaching
@SpringBootApplication
public class Uniclub14Application {

    public static void main(String[] args) {
        SpringApplication.run(Uniclub14Application.class, args);
    }
}
