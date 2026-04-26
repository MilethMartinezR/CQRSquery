package edu.uptc.swii.cqrsquery;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@EnableKafka
@SpringBootApplication
public class CqrsqueryApplication {

    public static void main(String[] args) {
        SpringApplication.run(CqrsqueryApplication.class, args);
    }
}
