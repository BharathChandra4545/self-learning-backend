package com.klu.util;

public class ResumeParserUtil {

    public static String extractSkills(String resumeText) {

        if (resumeText == null) return "No Skills Found";

        if (resumeText.toLowerCase().contains("java"))
            return "Java Developer";

        if (resumeText.toLowerCase().contains("python"))
            return "Python Developer";

        return "General Skills";
    }
}