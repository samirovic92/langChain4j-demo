package com.sei.agent;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface CourseAdvisorAgent {

    @Agent(
            description = "Recommend the next course for a student based on their background.",
            outputKey = "recommendation"
    )
    @UserMessage("""
            You are a course advisor agent.
            
            Student Background: {{background}}
            
            recommend a course for the student based on their background.
            
            Explain why you recommend in 2 sentences
            """)
    String recommend(@V("background") String background);
}
