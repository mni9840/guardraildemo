package com.example.guardraildemo;

import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.guardrail.InputGuardrail;
import dev.langchain4j.guardrail.InputGuardrailResult;

public class ChatInputGuardrail implements InputGuardrail {
    public InputGuardrailResult validate(UserMessage userMessage) {
        if (userMessage.singleText().toLowerCase().contains("cheating") ||
            userMessage.singleText().toLowerCase().contains("cheat")) {
            return fatal("Cheating is not allowed!");
        }
        return InputGuardrailResult.success();
    }
}
