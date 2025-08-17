package com.example.guardraildemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.guardraildemo.service.Assistant;

import dev.langchain4j.guardrail.InputGuardrailException;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
public class ChatController {
    private Assistant assitant;

    @GetMapping("/chat")
    String chat(String userMessage) {
        try {
            return assitant.chat(userMessage);
        }
        catch(InputGuardrailException e) {
            return e.getLocalizedMessage();
        }
    }
}
