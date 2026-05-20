package com.example.flagquizpro;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "flagquiz.db";
    private static final int DATABASE_VERSION = 1;

    // Имя таблицы и колонки
    private static final String TABLE_NAME = "game_results";
    private static final String COLUMN_ID = "_id";
    private static final String COLUMN_SCORE = "score";
    private static final String COLUMN_TOTAL_QUESTIONS = "total_questions";
    private static final String COLUMN_TOTAL_GUESSES = "total_guesses";
    private static final String COLUMN_DATE = "date";

    // SQL команда для создания таблицы
    private static final String CREATE_TABLE =
            "CREATE TABLE " + TABLE_NAME + " (" +
                    COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_SCORE + " INTEGER, " +
                    COLUMN_TOTAL_QUESTIONS + " INTEGER, " +
                    COLUMN_TOTAL_GUESSES + " INTEGER, " +
                    COLUMN_DATE + " TEXT" +
                    ")";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    // Сохранить результат игры
    public long saveResult(int score, int totalQuestions, int totalGuesses, String date) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_SCORE, score);
        values.put(COLUMN_TOTAL_QUESTIONS, totalQuestions);
        values.put(COLUMN_TOTAL_GUESSES, totalGuesses);
        values.put(COLUMN_DATE, date);
        return db.insert(TABLE_NAME, null, values);
    }

    // Получить все результаты
    public List<GameResult> getAllResults() {
        List<GameResult> results = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_NAME, null, null, null, null, null, COLUMN_ID + " DESC");

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID));
                int score = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_SCORE));
                int totalQuestions = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_TOTAL_QUESTIONS));
                int totalGuesses = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_TOTAL_GUESSES));
                String date = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DATE));
                results.add(new GameResult(id, score, totalQuestions, totalGuesses, date));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return results;
    }

    // Удалить все результаты
    public void deleteAllResults() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_NAME, null, null);
    }
}