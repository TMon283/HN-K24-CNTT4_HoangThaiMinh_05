package org.example.hackathon_de05.controller;

import lombok.RequiredArgsConstructor;
import org.example.hackathon_de05.service.RAGService;
import org.example.hackathon_de05.service.TicketOrderService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/chat")
@RequiredArgsConstructor
public class ChatController {
    private final RAGService ragService;
    private final TicketOrderService ticketOrderService;
    private final ChatClient chatClient;

    @PostMapping("/upload")
    public ResponseEntity<String> upload(@RequestParam("file") MultipartFile file) {
        Resource resource = file.getResource();
        return ResponseEntity.ok().body(ragService.getDocument(resource));
    }

    @PostMapping("/search")
    public String chat(@RequestParam String prompt,
                       @RequestParam String conversationId) {
        return chatClient.prompt().system("""
                Bạn là một trợ lý AI chat bot. Bạn có thể trả lời các câu hỏi của người dùng về
                các chuyến xe buýt, tuyến xe, và các thông tin liên quan đến nhà xe. Bạn có 
                thể sử dụng các thông tin từ cơ sở dữ liệu và các tài liệu đã được vector hóa 
                và các tool tương ứng để trả lời câu hỏi của người dùng.
                1. tool {searchTripByName}: Tìm kiếm các chuyến xe buýt theo tên chuyến.
                2. tool {searchTripByRoute}: Tìm kiếm các chuyến xe buýt theo tuyến đường.
                3. tool {getTravelInfo}: Lấy thông tin chuyến xe
                """)
                .user(prompt)
                .advisors(a -> a.param("chat_memory_conversation_id", conversationId))
                .advisors(a -> a.param("searchTripByName", ticketOrderService))
                .advisors(a -> a.param("searchTripByRoute", ticketOrderService))
                .advisors(a -> a.param("getTravelInfo", ticketOrderService))
                .call()
                .content();
    }
}
