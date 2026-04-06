package com.klu.service;

import org.springframework.stereotype.Service;

@Service
public class StudyPlanService {

    public String addTask(String task) {
        return "Task added: " + task;
    }
}