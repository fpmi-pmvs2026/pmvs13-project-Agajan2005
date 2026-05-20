package com.example.flagquizpro;

import org.junit.Test;
import static org.junit.Assert.*;

public class DatabaseHelperTest {

    @Test
    public void testGameResultModel() {
        GameResult result = new GameResult(1, 8, 10, 12, "2024-01-15 14:30:00");

        assertEquals(1, result.getId());
        assertEquals(8, result.getScore());
        assertEquals(10, result.getTotalQuestions());
        assertEquals(12, result.getTotalGuesses());
        assertEquals("2024-01-15 14:30:00", result.getDate());
    }

    @Test
    public void testCountryModel() {
        Country country = new Country();
        country.name = "Russia";
        country.flagUrl = "https://example.com/russia.png";

        assertEquals("Russia", country.name);
        assertEquals("https://example.com/russia.png", country.flagUrl);
    }

    @Test
    public void testScoreCalculation() {
        int correctAnswers = 8;
        int totalQuestions = 10;
        int accuracy = correctAnswers * 100 / totalQuestions;

        assertEquals(80, accuracy);
    }

    @Test
    public void testTotalGuessesCalculation() {
        int correctAnswers = 8;
        int totalQuestions = 10;
        int totalGuesses = 12;
        int wrongAnswers = totalGuesses - correctAnswers;

        assertEquals(4, wrongAnswers);
    }
}