package muc.ai.mcp.config;

import muc.ai.mcp.tools.BookService;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * MCP 工具注册
 */
@Configuration
public class McpToolsConfig {

    @Bean
    public ToolCallbackProvider bookTools() {
        return MethodToolCallbackProvider.builder()
                .toolObjects(new BookService()) // 注册 BookService 工具
                .build();
    }
}
