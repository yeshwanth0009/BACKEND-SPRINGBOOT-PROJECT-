package com.samvidhan.connect.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.samvidhan.connect.dto.AIChatRequest;
import com.samvidhan.connect.dto.AIChatResponse;
import com.samvidhan.connect.service.AIChatService;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin(origins = "*")
public class AIChatController {

    @Autowired
    private AIChatService aiChatService;

    @PostMapping("/chat")
    public AIChatResponse chat(@RequestBody AIChatRequest request) {
        String reply = aiChatService.askQuestion(request.getMessage());
        return new AIChatResponse(reply);
    }
}