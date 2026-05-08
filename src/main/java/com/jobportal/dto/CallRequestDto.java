package com.jobportal.dto;

import jakarta.validation.constraints.NotNull;

public record CallRequestDto(
        @NotNull Long conversationId,
        @NotNull Long requestedByUserId
) {}
