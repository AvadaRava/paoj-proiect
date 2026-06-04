package com.elearning.model;
import java.util.ArrayList;
import java.util.List;

public class Quiz {
    private int id;
    private String title;
    private List<Question> questions = new ArrayList<>();

    public Quiz(int id, String title) {
        this.id = id;
        this.title = title;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    
    public void addQuestion(Question q) {
        questions.add(q);
    }
}