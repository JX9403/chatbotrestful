package teamfour.example.chatbotrestful.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import teamfour.example.chatbotrestful.entity.ChatHistory;
import teamfour.example.chatbotrestful.repository.ChatHistoryRepository;
import teamfour.example.chatbotrestful.service.ChatService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ChatServiceImpl implements ChatService {

    private final ChatHistoryRepository repository;

    @Value("${python.ai-url}")
    private String aiUrl;

    @Override
    public ChatHistory askAi(String question) {
        RestTemplate restTemplate = new RestTemplate();
        Map<String, String> requestBody = Map.of("question", question);
        Map response = restTemplate.postForObject(aiUrl, requestBody, Map.class);

        String answer = (String) response.get("answer");

        ChatHistory chat = ChatHistory.builder()
                .question(question)
                .answer(answer)
                .createdAt(LocalDateTime.now())
                .build();

        repository.save(chat);
        return chat;
    }

    @Override
    public List<ChatHistory> getAllHistory() {
        return repository.findAll();
    }
}
