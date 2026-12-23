package com.pluralsight.sneakerdrops8;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.pluralsight")
@org.springframework.data.jpa.repository.config.EnableJpaRepositories(basePackages = "com.pluralsight")
@org.springframework.boot.persistence.autoconfigure.EntityScan(basePackages = "com.pluralsight")
public class SneakerDrops8Application {

    public static void main(String[] args) {
        SpringApplication.run(SneakerDrops8Application.class, args);
    }

}
