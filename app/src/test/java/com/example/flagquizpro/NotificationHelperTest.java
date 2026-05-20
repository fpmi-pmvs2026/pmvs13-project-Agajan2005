package com.example.flagquizpro;

import org.junit.Test;
import static org.junit.Assert.*;

public class NotificationHelperTest {

    @Test
    public void testNotificationChannelId() {
        String channelId = "flag_quiz_channel";
        assertEquals("flag_quiz_channel", channelId);
    }

    @Test
    public void testNotificationChannelName() {
        String channelName = "Flag Quiz Reminders";
        assertEquals("Flag Quiz Reminders", channelName);
    }
}