package org.example.experiments.foodb.ai.mcp.webflux;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FoodbMcpWebFluxApplication {
    private FoodbMcpWebFluxApplication() {
    }

    static void main(String[] args) {
		SpringApplication.run(FoodbMcpWebFluxApplication.class, args);
	}
}
