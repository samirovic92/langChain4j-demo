package com.sei.tools;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;

public interface CourseAssistant {

    @SystemMessage("""
            You are a helpful assistant that provides information about courses.
            do not provide any information about courses that are not listed below.
            """)
    @UserMessage("{{it}}")
    String chat(String message);
}
