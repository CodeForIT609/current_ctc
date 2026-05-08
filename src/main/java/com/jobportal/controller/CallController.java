package com.jobportal.controller;

import com.jobportal.dto.CallRequestDto;
import com.jobportal.entity.CallRequest;
import com.jobportal.service.CallService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/calls")
@RequiredArgsConstructor
public class CallController {

    private final CallService callService;

    @PostMapping("/request")
    public CallRequest requestCall(@Valid @RequestBody CallRequestDto dto) {
        return callService.requestCall(dto.conversationId(), dto.requestedByUserId());
    }
}
