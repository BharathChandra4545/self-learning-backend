package com.klu.service;

import org.springframework.stereotype.Service;

@Service
public class AdminService {

    public String createRoadmap(String student) {
        return "Roadmap created for " + student;
    }

    public String deleteUser(int id) {
        return "User deleted: " + id;
    }
}