package com.jobportal.service;

import com.jobportal.entity.CallRequest;

public interface CallService {
    CallRequest requestCall(Long conversationId, Long requestedByUserId);
}
