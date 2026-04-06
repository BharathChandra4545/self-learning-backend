package com.klu.service;

import org.springframework.stereotype.Service;

@Service
public class WebinarService {

    public String createWebinar(String title) {
        return "Webinar created: " + title;
    }
}