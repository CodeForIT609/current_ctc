package com.jobportal.controller;

import com.jobportal.dto.SendMessageRequest;
import com.jobportal.entity.ChatMessage;
import com.jobportal.service.ChatService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @PostMapping("/messages")
    public ChatMessage sendMessage(@Valid @RequestBody SendMessageRequest request) {
        return chatService.sendMessage(request);
    }

    @GetMapping("/messages/{conversationId}")
    public List<ChatMessage> messages(@PathVariable Long conversationId) {
        return chatService.getConversationMessages(conversationId);
    }

    @GetMapping("/ai/icebreaker")
    public String aiIcebreaker(@RequestParam Long jobId, @RequestParam Long candidateId) {
        return chatService.generateAiIcebreaker(jobId, candidateId);
    }
}
