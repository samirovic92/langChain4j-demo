package com.sei.agent;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.V;

public interface CourseWorkflows {
    @Agent
    public String recommendCourse(@V("background") String background);

}
