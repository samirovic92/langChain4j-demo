package com.sei;

import dev.langchain4j.model.anthropic.AnthropicChatModel;
import dev.langchain4j.service.AiServices;

import static com.sei.App.CLAUDE_MODEL;

public class AiserviceExample {

    public static void main(String[] args) {
        AnthropicChatModel chatModel = AnthropicChatModel.builder()
                .modelName(CLAUDE_MODEL)
                .apiKey(System.getenv("ANTHROPIC_API_KEY"))
                .build();

        // Call the LearningAssistant interface to get a response
        LearningAssistant assistant = AiServices.create(LearningAssistant.class, chatModel);
        String explanation = assistant.explain("Microservices architecture");

        System.out.println(explanation);
    }
}
