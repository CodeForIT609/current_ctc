package com.jobportal.service;

import com.jobportal.dto.SendMessageRequest;
import com.jobportal.entity.ChatMessage;
import java.util.List;

public interface ChatService {
    ChatMessage sendMessage(SendMessageRequest request);
    List<ChatMessage> getConversationMessages(Long conversationId);
    String generateAiIcebreaker(Long jobId, Long candidateId);
}
