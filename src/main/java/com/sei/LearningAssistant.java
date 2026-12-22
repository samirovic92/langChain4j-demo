package com.sei;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface LearningAssistant {

    @SystemMessage(
            """
                    You are a helpful assistant. 
            """
    )
    @UserMessage(
            """
                    Explain the following topic in simple terms: {topic}
            """
    )
    String explain(@V("topic") String topic);
}
