package com.klu.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/resume")
public class ResumeController {

    @PostMapping("/upload")
    public String uploadResume() {
        return "Resume Uploaded";
    }

    @GetMapping("/analyze")
    public String analyzeResume() {
        return "Resume Analysis Done";
    }
}