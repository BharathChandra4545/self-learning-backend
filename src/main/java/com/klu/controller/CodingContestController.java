package com.klu.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/coding")
public class CodingContestController {

    @GetMapping("/contest")
    public String startContest() {
        return "Coding Contest Started";
    }

    @PostMapping("/submit")
    public String submitCode() {
        return "Code Submitted";
    }
}