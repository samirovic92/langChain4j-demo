package com.sei.tools;

import com.sei.App;
import dev.langchain4j.model.anthropic.AnthropicChatModel;
import dev.langchain4j.service.AiServices;

public class ToolExample {

    static void main() {
        AnthropicChatModel chatModel = AnthropicChatModel.builder()
                .modelName(App.CLAUDE_MODEL)
                .apiKey(System.getenv("ANTHROPIC_API_KEY"))
                .build();

        CourseAssistant courseAssistant = AiServices.builder(CourseAssistant.class)
                .chatModel(chatModel)
                .tools(new CourseTools())
                .build();

        System.out.println(courseAssistant.chat("What is the price and duration of Java course?"));

    }
}
