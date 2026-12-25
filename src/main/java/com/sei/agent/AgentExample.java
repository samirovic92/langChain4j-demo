package com.sei.agent;

import com.sei.App;
import dev.langchain4j.agentic.AgenticServices;
import dev.langchain4j.model.anthropic.AnthropicChatModel;

public class AgentExample {
    static void main() {
        AnthropicChatModel chatModel = AnthropicChatModel.builder()
                .modelName(App.CLAUDE_MODEL)
                .apiKey(System.getenv("ANTHROPIC_API_KEY"))
                .build();

        var courseAdvisorAgent = AgenticServices.agentBuilder(CourseAdvisorAgent.class)
                .chatModel(chatModel)
                .build();
        var learningPathAgent = AgenticServices.agentBuilder(LearningPathAgent.class)
                .chatModel(chatModel)
                .build();
        var courseWorkflows = AgenticServices.supervisorBuilder(CourseWorkflows.class)
                .subAgents(courseAdvisorAgent, learningPathAgent)
                .chatModel(chatModel)
                .build();

        var response = courseWorkflows.recommendCourse("I am a beginner in programming and have some experience with Python. I want to learn Java for web development.");

        System.out.println(response);


    }
}
