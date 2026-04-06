package com.klu.service;

import org.springframework.stereotype.Service;

@Service
public class MockInterviewService {

    public String getQuestions() {
        return "Mock Questions";
    }
}