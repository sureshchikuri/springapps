package com.main.application;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.main")
@org.springframework.boot.orm.jpa.EntityScan("com.main.model")
@org.springframework.data.jpa.repository.config.EnableJpaRepositories("com.main.dao")
public class Application {
 
 
    public static void main(String[] args) {
       
        SpringApplication.run(Application.class, args);
    }
}
