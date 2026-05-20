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
public class HistoryActivityTest {

    @Rule
    public ActivityScenarioRule<HistoryActivity> activityRule =
            new ActivityScenarioRule<>(HistoryActivity.class);

    @Test
    public void testHistoryActivityIsDisplayed() {
        onView(withId(R.id.toolbar)).check(matches(isDisplayed()));
    }

    @Test
    public void testListViewIsDisplayed() {
        onView(withId(R.id.listViewHistory)).check(matches(isDisplayed()));
    }
}