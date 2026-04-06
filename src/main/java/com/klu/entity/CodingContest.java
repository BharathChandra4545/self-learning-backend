package com.klu.entity;

import jakarta.persistence.*;

@Entity
public class CodingContest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String title;
    private int score;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }
}