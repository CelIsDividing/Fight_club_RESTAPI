package com.ergela.fighterservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class FighterServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(FighterServiceApplication.class, args);
    }

}
