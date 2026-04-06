package com.klu.util;

public class CareerRecommendationUtil {

    public static String recommendCareer(String skill) {

        if (skill == null) return "General Career";

        switch (skill.toLowerCase()) {
            case "coding":
                return "Software Engineer";
            case "biology":
                return "Doctor";
            case "business":
                return "Entrepreneur";
            default:
                return "General Career";
        }
    }
}