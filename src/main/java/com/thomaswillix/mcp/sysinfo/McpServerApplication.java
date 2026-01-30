package com.thomaswillix.mcp.sysinfo;

import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import com.thomaswillix.mcp.sysinfo.service.SystemInfoService;

@SpringBootApplication
public class McpServerApplication {
    public static void main(String[] args) {
        SpringApplication.run(McpServerApplication.class, args);
    }
    @Bean
    public ToolCallbackProvider systemInfoTools(SystemInfoService systemInfoService) {
        return  MethodToolCallbackProvider.builder().toolObjects(systemInfoService).build();
    }
}
