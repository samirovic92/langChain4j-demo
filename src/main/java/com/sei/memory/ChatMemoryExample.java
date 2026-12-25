package com.sei.memory;

import com.sei.App;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.anthropic.AnthropicChatModel;
import dev.langchain4j.service.AiServices;

public class ChatMemoryExample {

    static void main(String[] args) {
        AnthropicChatModel chatModel = AnthropicChatModel.builder()
                .modelName(App.CLAUDE_MODEL)
                .apiKey(System.getenv("ANTHROPIC_API_KEY"))
                .build();

        MemoryAssistant memoryAssistant = AiServices.builder(MemoryAssistant.class)
                .chatModel(chatModel)
                .chatMemoryProvider(memoryId -> MessageWindowChatMemory.withMaxMessages(10))
                .build();

        System.out.println(
                memoryAssistant.chat("user1", "My name is Samir. I am a software engineer with 5 years of experience in Java and Python."));
        System.out.println(
                memoryAssistant.chat("user1", "Can you summarize my background and experience?"));
    }
}
