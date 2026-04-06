package com.klu.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/study")
public class StudyPlanController {

    @GetMapping("/plan")
    public String getPlan() {
        return "Study Plan Loaded";
    }

    @PostMapping("/add-task")
    public String addTask(@RequestParam String task) {
        return "Task Added: " + task;
    }
}