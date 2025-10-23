package teamfour.example.chatbotrestful.controller;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import teamfour.example.chatbotrestful.entity.ChatHistory;
import teamfour.example.chatbotrestful.service.ChatService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ChatController {

    private final ChatService chatService;

    @PostMapping("/ask")
    public ChatHistory ask(@RequestBody Map<String, String> request) {
        String question = request.get("question");
        return chatService.askAi(question);
    }

    @GetMapping("/history")
    public List<ChatHistory> history() {
        return chatService.getAllHistory();
    }
}
