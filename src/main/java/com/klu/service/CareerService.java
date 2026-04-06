package com.klu.service;

import org.springframework.stereotype.Service;

@Service
public class CareerService {

    public String recommendCareer(String skill) {
        if (skill.equalsIgnoreCase("coding"))
            return "Software Engineer";
        return "General Career";
    }
}