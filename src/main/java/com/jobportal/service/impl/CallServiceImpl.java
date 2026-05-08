package com.jobportal.service.impl;

import com.jobportal.entity.*;
import com.jobportal.repository.*;
import com.jobportal.service.CallService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CallServiceImpl implements CallService {

    private final ConversationRepository conversationRepository;
    private final UserRepository userRepository;
    private final CallRequestRepository callRequestRepository;

    @Override
    public CallRequest requestCall(Long conversationId, Long requestedByUserId) {
        Conversation conversation = conversationRepository.findById(conversationId)
                .orElseThrow(() -> new IllegalArgumentException("Conversation not found"));
        User requester = userRepository.findById(requestedByUserId)
                .orElseThrow(() -> new IllegalArgumentException("Requester not found"));

        boolean approved = requester.getRole() == UserRole.HR;

        CallRequest callRequest = CallRequest.builder()
                .conversation(conversation)
                .requestedBy(requester)
                .approved(approved)
                .build();

        return callRequestRepository.save(callRequest);
    }
}
