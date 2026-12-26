package org.example.experiments.foodb.ai.mcp.tools;

import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

@Component
public class FoodbTools {
    @McpTool(description = "Get data")
    public String getData(@McpToolParam(description = "Food ID") int id) {
        return "Info for " + id;
    }
}
