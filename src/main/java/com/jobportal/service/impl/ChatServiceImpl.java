package com.jobportal.service.impl;

import com.jobportal.dto.SendMessageRequest;
import com.jobportal.entity.*;
import com.jobportal.repository.*;
import com.jobportal.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ChatServiceImpl implements ChatService {

    private final ChatMessageRepository chatMessageRepository;
    private final ConversationRepository conversationRepository;
    private final UserRepository userRepository;
    private final JobRepository jobRepository;
    private final ChatClient.Builder chatClientBuilder;

    @Override
    public ChatMessage sendMessage(SendMessageRequest request) {
        Conversation conversation = conversationRepository.findById(request.conversationId())
                .orElseThrow(() -> new IllegalArgumentException("Conversation not found"));
        User sender = userRepository.findById(request.senderId())
                .orElseThrow(() -> new IllegalArgumentException("Sender not found"));

        ChatMessage chatMessage = ChatMessage.builder()
                .conversation(conversation)
                .sender(sender)
                .message(request.message())
                .sentAt(Instant.now())
                .build();

        return chatMessageRepository.save(chatMessage);
    }

    @Override
    public List<ChatMessage> getConversationMessages(Long conversationId) {
        return chatMessageRepository.findByConversationIdOrderBySentAtAsc(conversationId);
    }

    @Override
    public String generateAiIcebreaker(Long jobId, Long candidateId) {
        Job job = jobRepository.findById(jobId).orElseThrow(() -> new IllegalArgumentException("Job not found"));
        User candidate = userRepository.findById(candidateId).orElseThrow(() -> new IllegalArgumentException("Candidate not found"));

        String prompt = "Create a short professional first message from candidate " + candidate.getFullName() +
                " to HR for this role: " + job.getTitle() + " at " + job.getCompany() + ". Keep it under 60 words.";

        return chatClientBuilder.build().prompt(prompt).call().content();
    }
}
