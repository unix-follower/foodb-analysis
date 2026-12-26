package org.example.experiments.foodb.ai.mcp.webflux.tools;

import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class FoodbTools {
    @McpTool(description = "Get data")
    public Mono<String> getData(@McpToolParam(description = "Food ID") int id) {
        return Mono.just("Info for " + id);
    }
}
