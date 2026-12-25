package com.sei.memory;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.UserMessage;

public interface MemoryAssistant {

    @UserMessage("{it}")
    public String chat(@MemoryId String memoryId, String it);
}
