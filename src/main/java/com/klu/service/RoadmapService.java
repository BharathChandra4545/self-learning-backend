package com.klu.service;

import org.springframework.stereotype.Service;

@Service
public class RoadmapService {

    public String assignRoadmap(String student) {
        return "Roadmap assigned to " + student;
    }
}