package com.example.flagquizpro;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

public class QuizReminderWorker extends Worker {

    public QuizReminderWorker(@NonNull Context context, @NonNull WorkerParameters params) {
        super(context, params);
    }

    @NonNull
    @Override
    public Result doWork() {
        // Показываем уведомление
        NotificationHelper.showNotification(
                getApplicationContext(),
                "🎯 FlagQuiz Pro",
                "Play a new quiz today and test your knowledge!"
        );
        return Result.success();
    }
}