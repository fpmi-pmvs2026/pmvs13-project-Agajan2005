package com.example.flagquizpro;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.List;

public class HistoryAdapter extends ArrayAdapter<GameResult> {

    public HistoryAdapter(Context context, List<GameResult> results) {
        super(context, 0, results);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(android.R.layout.simple_list_item_2, parent, false);
        }

        GameResult result = getItem(position);

        TextView text1 = convertView.findViewById(android.R.id.text1);
        TextView text2 = convertView.findViewById(android.R.id.text2);

        text1.setText(result.getDate());
        text2.setText("Score: " + result.getScore() + "/" + result.getTotalQuestions() +
                " | Guesses: " + result.getTotalGuesses());

        return convertView;
    }
}