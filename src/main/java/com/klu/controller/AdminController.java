package com.klu.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @GetMapping("/dashboard")
    public String dashboard() {
        return "Admin Dashboard";
    }

    @PostMapping("/create-webinar")
    public String createWebinar(@RequestParam String title) {
        return "Webinar Created: " + title;
    }

    @PostMapping("/create-roadmap")
    public String createRoadmap(@RequestParam String student) {
        return "Roadmap created for: " + student;
    }

    @DeleteMapping("/delete-user/{id}")
    public String deleteUser(@PathVariable int id) {
        return "User deleted: " + id;
    }
}