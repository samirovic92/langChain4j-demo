package com.sei.agent;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface LearningPathAgent {

    @Agent(
            description = "Create a learning plan",
            outputKey = "learningPath"
    )
    @UserMessage("""
            You are a technical learning path creator.
            
            Course recommendation: {{recommendation}}
            
            Create a simple 4 weeks learning path for the course recommendation.
            
            """)
    String createPlan(@V("recommendation") String recommendation);
}
