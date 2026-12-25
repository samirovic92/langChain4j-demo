package com.sei.promptTemplate;

import dev.langchain4j.model.anthropic.AnthropicChatModel;
import dev.langchain4j.model.input.Prompt;
import dev.langchain4j.model.input.PromptTemplate;

import java.util.Map;

import static com.sei.App.CLAUDE_MODEL;

public class PromptTemplateExample {

    public static void main(String[] args) {
        AnthropicChatModel chatModel = AnthropicChatModel.builder()
                .modelName(CLAUDE_MODEL)
                .apiKey(System.getenv("ANTHROPIC_API_KEY"))
                .build();

        // using PromptTemplate to generate a response
        PromptTemplate template = PromptTemplate.from("Explain the following topic in simple terms: {{topic}}");
        Prompt prompt = template.apply(Map.of("topic", "Microservices architecture"));
        String response2 = chatModel.chat(prompt.text());

        System.out.println(response2);
    }
}
