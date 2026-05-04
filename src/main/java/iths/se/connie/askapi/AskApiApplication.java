package iths.se.connie.askapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AskApiApplication {

    public static void main(String[] args) {

        System.getenv().forEach((k, v) -> {
            if (k.contains("GOOGLE")) {
                System.out.println(k + " = " + v);
            }
        });

        SpringApplication.run(AskApiApplication.class, args);
    }
}

