package com.klu.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/assessment")
public class AssessmentController {

    @GetMapping("/start")
    public String startAssessment() {
        return "Assessment Started";
    }

    @PostMapping("/submit")
    public String submitAssessment() {
        return "Assessment Submitted";
    }
}