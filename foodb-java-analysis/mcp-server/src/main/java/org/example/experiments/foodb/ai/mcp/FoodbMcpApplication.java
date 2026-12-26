package org.example.experiments.foodb.ai.mcp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FoodbMcpApplication {
    private FoodbMcpApplication() {
    }

    static void main(String[] args) {
		SpringApplication.run(FoodbMcpApplication.class, args);
	}
}
