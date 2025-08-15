package muc.ai.mcp.tools;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class BookService {

    private static final Logger log = LoggerFactory.getLogger(BookService.class);
    private static final Map<String, String> BOOK_DATA = Map.of(
            "汇编语言", "王爽",
            "Effective java", "Joshua Bloch",
            "浪潮之巅", "吴军",
            "高性能MySQL", "施瓦茨",
            "Java编程思想", "Bruce Eckel",
            "深入理解Java虚拟机", "周志明"
    );

    @Tool(description = "根据书名获取作者")
    public Map<String, String> getAuthor(@ToolParam(description = "书名") String bookName) {
        log.info("getAuthor: {}", bookName);
        String author = BOOK_DATA.get(bookName);
        return author != null ? Map.of(bookName, author) : Map.of(bookName, "未知作者");
    }

    @Tool(description = "检查书籍是否存在")
    public Map<String, Boolean> bookExists(@ToolParam(description = "书名")String bookName) {
        log.info("bookExists: {}", bookName);
        return Map.of(bookName, BOOK_DATA.containsKey(bookName));
    }

    @Tool(description = "获取所有书籍列表")
    public Map<String, String> getAllBooks() {
        log.info("getAllBooks...");
        return BOOK_DATA;
    }
}
