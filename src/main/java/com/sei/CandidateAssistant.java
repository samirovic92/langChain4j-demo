package com.sei;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;

public interface CandidateAssistant {

    @UserMessage("Exract the candidate information from the following description: {{resume}}")
    Candidate extract(String resume);
}
