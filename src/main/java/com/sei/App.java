package com.sei;

import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.anthropic.AnthropicChatModel;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.input.Prompt;
import dev.langchain4j.model.input.PromptTemplate;
import dev.langchain4j.service.AiServices;

import java.util.Map;

public class App
{
    public final static String CLAUDE_MODEL = "claude-haiku-5-5";

    public static void main( String[] args )
    {
        // Call LLM API to get a response using the Anthropic Chat Model
        AnthropicChatModel chatModel = AnthropicChatModel.builder()
                .modelName(CLAUDE_MODEL)
                .apiKey(System.getenv("ANTHROPIC_API_KEY"))
                .build();

        SystemMessage systemMessage = SystemMessage.from("You are a helpful assistant.");
        UserMessage userMessage = UserMessage.from("Explain the Microservices architecture in simple terms.");
        ChatResponse response1 = chatModel.chat(systemMessage, userMessage);

        System.out.println(response1.aiMessage().text());


    }
}
