package com.klu.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/webinar")
public class WebinarController {

    @GetMapping("/list")
    public String getWebinars() {
        return "Webinars List";
    }

    @PostMapping("/create")
    public String createWebinar(@RequestParam String title) {
        return "Webinar Created: " + title;
    }
}