package com.sei.structuredOutput;

import java.util.List;

public record Candidate(
        String name,
        int experience,
        List<String> skills
) { }
