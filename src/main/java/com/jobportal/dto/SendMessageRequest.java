package com.jobportal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record SendMessageRequest(
        @NotNull Long conversationId,
        @NotNull Long senderId,
        @NotBlank String message
) {}
