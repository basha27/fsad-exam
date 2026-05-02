package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Date;

@SpringBootApplication
public class ClientDemo implements CommandLineRunner {

    @Autowired
    private VehicleRepository repo;

    public static void main(String[] args) {
        SpringApplication.run(ClientDemo.class, args);
    }

    @Override
    public void run(String... args) {

        // INSERT
        Vehicle v = new Vehicle();
        v.setName("Car");
        v.setDescription("BMW");
        v.setDate(new Date());
        v.setStatus("Available");

        repo.save(v);

        // UPDATE
        Vehicle v2 = repo.findById(1).orElse(null);
        if(v2 != null) {
            v2.setName("Updated Car");
            v2.setStatus("Sold");
            repo.save(v2);
        }

        System.out.println("Done");
    }
}