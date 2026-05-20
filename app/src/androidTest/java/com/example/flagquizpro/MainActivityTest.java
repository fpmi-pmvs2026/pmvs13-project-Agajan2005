package com.example.flagquizpro;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.filters.LargeTest;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

@RunWith(AndroidJUnit4.class)
@LargeTest
public class MainActivityTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void testMainActivityIsDisplayed() {
        // Просто проверяем, что главная активность открылась
        onView(withId(R.id.toolbar)).check(matches(isDisplayed()));
    }

    @Test
    public void testQuestionTextViewExists() {
        // Проверяем, что TextView с вопросом существует на экране
        onView(withId(R.id.questionNumberTextView)).check(matches(isDisplayed()));
    }

    @Test
    public void testFlagImageViewExists() {
        // Проверяем, что ImageView для флага существует
        onView(withId(R.id.flagImageView)).check(matches(isDisplayed()));
    }
}