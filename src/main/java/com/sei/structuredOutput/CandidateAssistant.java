package com.sei.structuredOutput;

import dev.langchain4j.service.UserMessage;

public interface CandidateAssistant {

    @UserMessage("Exract the candidate information from the following description: {{resume}}")
    Candidate extract(String resume);
}
