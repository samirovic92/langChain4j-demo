package com.sei.structuredOutput;

import dev.langchain4j.model.anthropic.AnthropicChatModel;
import dev.langchain4j.service.AiServices;

import static com.sei.App.CLAUDE_MODEL;

public class StructuredOutputExample {
    public static void main(String[] args) {

        AnthropicChatModel chatModel = AnthropicChatModel.builder()
                .modelName(CLAUDE_MODEL)
                .apiKey(System.getenv("ANTHROPIC_API_KEY"))
                .build();

        CandidateAssistant candidateAssistant = AiServices.create(CandidateAssistant.class, chatModel);
        candidateAssistant.extract("""
                John Doe is a software engineer with 5 years of experience in Java and Python. 
                He has worked on various web applications and has a strong background in microservices architecture.
                """);
    }
}
