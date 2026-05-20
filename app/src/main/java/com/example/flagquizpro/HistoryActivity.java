package com.example.flagquizpro;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import java.util.List;

public class HistoryActivity extends AppCompatActivity {

    private ListView listViewHistory;
    private TextView textViewEmpty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        listViewHistory = findViewById(R.id.listViewHistory);
        textViewEmpty = findViewById(R.id.textViewEmpty);

        loadHistory();
    }

    private void loadHistory() {
        DatabaseHelper dbHelper = new DatabaseHelper(this);
        List<GameResult> results = dbHelper.getAllResults();

        if (results.isEmpty()) {
            textViewEmpty.setVisibility(android.view.View.VISIBLE);
            listViewHistory.setVisibility(android.view.View.GONE);
        } else {
            textViewEmpty.setVisibility(android.view.View.GONE);
            listViewHistory.setVisibility(android.view.View.VISIBLE);

            HistoryAdapter adapter = new HistoryAdapter(this, results);
            listViewHistory.setAdapter(adapter);
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}