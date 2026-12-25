package com.sei.tools;

import dev.langchain4j.agent.tool.Tool;

public class CourseTools {

    @Tool("Get the price of a course")
    public String getCoursePrice(String courseName) {
        return switch (courseName) {
            case "Java" -> "$49.99";
            case "Python" -> "$59.99";
            case "Angular" -> "$39.99";
            default -> "Course not found";
        };
    }

    @Tool("Get the duration of a course")
    public String getCourseDuration(String courseName) {
        return switch (courseName) {
            case "Java" -> "6 weeks";
            case "Python" -> "8 weeks";
            case "Angular" -> "4 weeks";
            default -> "Course not found";
        };
    }

}
