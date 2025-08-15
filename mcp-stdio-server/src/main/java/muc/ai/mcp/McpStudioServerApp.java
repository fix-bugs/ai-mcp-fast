package muc.ai.mcp;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class McpStudioServerApp {

    private static final Logger log = LoggerFactory.getLogger(McpStudioServerApp.class);

    public static void main(String[] args) {
        log.info("McpStudioServerApp start...");
        SpringApplication.run(McpStudioServerApp.class, args);
    }
}
