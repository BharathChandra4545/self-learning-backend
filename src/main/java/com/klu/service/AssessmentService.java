package com.klu.service;

import org.springframework.stereotype.Service;

@Service
public class AssessmentService {

    public String startAssessment() {
        return "Assessment Started";
    }

    public String submitAssessment() {
        return "Assessment Submitted";
    }
}