package com.klu.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/roadmap")
public class RoadmapController {

    @GetMapping("/get")
    public String getRoadmap() {
        return "Roadmap Loaded";
    }

    @PostMapping("/assign")
    public String assignRoadmap(@RequestParam String student) {
        return "Roadmap assigned to " + student;
    }
}