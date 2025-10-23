package teamfour.example.chatbotrestful.service;

import teamfour.example.chatbotrestful.entity.ChatHistory;

import java.util.List;

public interface ChatService {
    ChatHistory askAi(String question);
    List<ChatHistory> getAllHistory();
}
