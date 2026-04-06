package com.klu.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/mock")
public class MockInterviewController {

    @GetMapping("/questions")
    public String getQuestions() {
        return "Mock Interview Questions";
    }

    @PostMapping("/submit")
    public String submitAnswer() {
        return "Answer Submitted";
    }
}