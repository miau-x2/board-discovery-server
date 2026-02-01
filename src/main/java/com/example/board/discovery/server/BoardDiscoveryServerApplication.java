package com.example.board.discovery.server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@EnableEurekaServer
@SpringBootApplication
public class BoardDiscoveryServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(BoardDiscoveryServerApplication.class, args);
    }

}
