package com.example.flagquizpro;

public class GameResult {
    private int id;
    private int score;
    private int totalQuestions;
    private int totalGuesses;
    private String date;

    // Конструктор для создания нового результата (без ID)
    public GameResult(int score, int totalQuestions, int totalGuesses, String date) {
        this.score = score;
        this.totalQuestions = totalQuestions;
        this.totalGuesses = totalGuesses;
        this.date = date;
    }

    // Конструктор для загрузки из БД (с ID)
    public GameResult(int id, int score, int totalQuestions, int totalGuesses, String date) {
        this.id = id;
        this.score = score;
        this.totalQuestions = totalQuestions;
        this.totalGuesses = totalGuesses;
        this.date = date;
    }

    // Getters
    public int getId() { return id; }
    public int getScore() { return score; }
    public int getTotalQuestions() { return totalQuestions; }
    public int getTotalGuesses() { return totalGuesses; }
    public String getDate() { return date; }

    // Setters
    public void setId(int id) { this.id = id; }
    public void setScore(int score) { this.score = score; }
    public void setTotalQuestions(int totalQuestions) { this.totalQuestions = totalQuestions; }
    public void setTotalGuesses(int totalGuesses) { this.totalGuesses = totalGuesses; }
    public void setDate(String date) { this.date = date; }
}