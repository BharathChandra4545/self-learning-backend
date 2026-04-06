package com.klu.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/career")
public class CareerController {

    @GetMapping("/recommend")
    public String recommendCareer(@RequestParam String skill) {
        if(skill.equalsIgnoreCase("coding"))
            return "Software Engineer";
        else
            return "General Career";
    }
}