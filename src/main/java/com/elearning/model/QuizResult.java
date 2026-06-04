package com.elearning.model;

public class QuizResult {
    private Student student;
    private Quiz quiz;
    private double score;

    public QuizResult(Student student, Quiz quiz, double score) {
        this.student = student;
        this.quiz = quiz;
        this.score = score;
    }

    public Student getStudent() { return student; }
    public Quiz getQuiz() { return quiz; }
    public double getScore() { return score; }

    @Override
    public String toString() {
        return "Studentul " + student.getName() + " a luat nota " + score + " la testul '" + quiz.getTitle() + "'";
    }
}