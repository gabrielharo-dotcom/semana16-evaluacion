package com.tecsup;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class ServicioServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ServicioServiceApplication.class, args);
    }
}
