package com.example.flagquizpro;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;

import com.bumptech.glide.Glide;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Random;

public class MainActivityFragment extends Fragment {

    private static final int FLAGS_IN_QUIZ = 10;

    private List<Country> allCountries;
    private List<String> quizCountriesList;
    private String correctAnswer;
    private String correctFlagUrl;
    private int totalGuesses;
    private int currentQuestionNumber = 0;  // Номер текущего вопроса (0-9)
    private int correctAnswers;  // Количество правильных ответов для сохранения
    private int guessRows = 4;
    private Random random;
    private Handler handler;
    private boolean isLoading = true;

    private TextView questionNumberTextView;
    private ImageView flagImageView;
    private TextView answerTextView;
    private Button[] guessButtons = new Button[8];
    private LinearLayout[] guessRowsLayouts = new LinearLayout[4];

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_main, container, false);

        questionNumberTextView = view.findViewById(R.id.questionNumberTextView);
        flagImageView = view.findViewById(R.id.flagImageView);
        answerTextView = view.findViewById(R.id.answerTextView);

        guessRowsLayouts[0] = view.findViewById(R.id.row1LinearLayout);
        guessRowsLayouts[1] = view.findViewById(R.id.row2LinearLayout);
        guessRowsLayouts[2] = view.findViewById(R.id.row3LinearLayout);
        guessRowsLayouts[3] = view.findViewById(R.id.row4LinearLayout);

        guessButtons[0] = view.findViewById(R.id.button1);
        guessButtons[1] = view.findViewById(R.id.button2);
        guessButtons[2] = view.findViewById(R.id.button3);
        guessButtons[3] = view.findViewById(R.id.button4);
        guessButtons[4] = view.findViewById(R.id.button5);
        guessButtons[5] = view.findViewById(R.id.button6);
        guessButtons[6] = view.findViewById(R.id.button7);
        guessButtons[7] = view.findViewById(R.id.button8);

        random = new Random();
        handler = new Handler();

        answerTextView.setText("Loading countries...");
        disableAllButtons();

        loadCountriesFromApi();

        return view;
    }

    private void loadCountriesFromApi() {
        CountryLoader countryLoader = new CountryLoader();
        countryLoader.loadCountries(new CountryLoader.CountriesCallback() {
            @Override
            public void onSuccess(List<Country> countries) {
                allCountries = countries;
                isLoading = false;
                answerTextView.setText("");
                enableAllButtons();
                Toast.makeText(getActivity(), "Loaded " + countries.size() + " countries!", Toast.LENGTH_SHORT).show();
                resetQuiz();
            }

            @Override
            public void onError(String error) {
                isLoading = false;
                answerTextView.setText("Using test data. Network error: " + error);
                Toast.makeText(getActivity(), "Network error, using test data", Toast.LENGTH_LONG).show();
                setupTestData();
                enableAllButtons();
                resetQuiz();
            }
        });
    }

    private void setupTestData() {
        allCountries = new ArrayList<>();
        String[] names = {"Russia", "United States", "France", "Germany", "China",
                "Japan", "Brazil", "Canada", "India", "Australia",
                "Italy", "Spain", "United Kingdom", "Mexico", "Egypt"};
        for (String name : names) {
            Country c = new Country();
            c.name = name;
            c.flagUrl = "";
            allCountries.add(c);
        }
    }

    private void disableAllButtons() {
        for (Button button : guessButtons) {
            button.setEnabled(false);
        }
    }

    private void enableAllButtons() {
        for (Button button : guessButtons) {
            button.setEnabled(true);
        }
    }

    private void resetQuiz() {
        if (isLoading || allCountries == null || allCountries.isEmpty()) return;

        currentQuestionNumber = 0;
        correctAnswers = 0;
        totalGuesses = 0;

        quizCountriesList = new ArrayList<>();
        List<Country> tempList = new ArrayList<>(allCountries);

        for (int i = 0; i < FLAGS_IN_QUIZ && i < tempList.size(); i++) {
            int randomIndex = random.nextInt(tempList.size());
            quizCountriesList.add(tempList.get(randomIndex).name);
            tempList.remove(randomIndex);
        }

        loadNextFlag();
    }

    private void resetButtonColors() {
        for (Button button : guessButtons) {
            button.setBackgroundColor(getResources().getColor(R.color.colorAccent));
            button.setTextColor(getResources().getColor(android.R.color.white));
        }
    }

    private void loadNextFlag() {
        if (quizCountriesList.isEmpty()) {
            saveGameResult();
            showGameCompleteDialog();
            return;
        }

        resetButtonColors();

        correctAnswer = quizCountriesList.remove(0);

        correctFlagUrl = "";
        for (Country country : allCountries) {
            if (country.name.equals(correctAnswer)) {
                correctFlagUrl = country.flagUrl;
                break;
            }
        }

        // Обновляем номер вопроса (currentQuestionNumber уже увеличен после ответа)
        questionNumberTextView.setText("Question " + (currentQuestionNumber + 1) + " of " + FLAGS_IN_QUIZ);

        if (correctFlagUrl != null && !correctFlagUrl.isEmpty()) {
            Glide.with(this)
                    .load(correctFlagUrl)
                    .placeholder(android.R.drawable.ic_menu_gallery)
                    .error(android.R.drawable.ic_menu_gallery)
                    .into(flagImageView);
        } else {
            flagImageView.setImageResource(android.R.drawable.ic_menu_gallery);
        }
        flagImageView.setContentDescription("Flag of " + correctAnswer);

        setupGuessButtons();

        answerTextView.setText("");
        answerTextView.setTextColor(getResources().getColor(android.R.color.black));
    }

    private void setupGuessButtons() {
        List<String> guessList = new ArrayList<>();
        guessList.add(correctAnswer);

        while (guessList.size() < 8 && allCountries != null) {
            int randomIndex = random.nextInt(allCountries.size());
            String randomCountry = allCountries.get(randomIndex).name;
            if (!guessList.contains(randomCountry)) {
                guessList.add(randomCountry);
            }
        }

        Collections.shuffle(guessList);

        for (int row = 0; row < guessRows; row++) {
            guessRowsLayouts[row].setVisibility(View.VISIBLE);
        }
        for (int row = guessRows; row < 4; row++) {
            guessRowsLayouts[row].setVisibility(View.GONE);
        }

        for (int i = 0; i < 8 && i < guessList.size(); i++) {
            guessButtons[i].setText(guessList.get(i));
            guessButtons[i].setEnabled(true);
            guessButtons[i].setOnClickListener(guessButtonListener);
        }
    }

    private void saveGameResult() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        String currentDate = sdf.format(new Date());

        DatabaseHelper dbHelper = new DatabaseHelper(getActivity());
        dbHelper.saveResult(correctAnswers, FLAGS_IN_QUIZ, totalGuesses, currentDate);
    }

    private void showGameCompleteDialog() {
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(getActivity());
        builder.setTitle("🎉 Quiz Complete! 🎉");
        builder.setMessage("Your score: " + correctAnswers + "/" + FLAGS_IN_QUIZ + "\n" +
                "Total guesses: " + totalGuesses + "\n" +
                "Accuracy: " + (correctAnswers * 100 / FLAGS_IN_QUIZ) + "%");
        builder.setPositiveButton("Play Again", (dialog, which) -> resetQuiz());
        builder.setNegativeButton("Exit", (dialog, which) -> getActivity().finish());
        builder.setCancelable(false);
        builder.show();
    }

    private final View.OnClickListener guessButtonListener = new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            if (isLoading) return;

            Button clickedButton = (Button) v;
            String guess = clickedButton.getText().toString();
            totalGuesses++;

            // Увеличиваем номер вопроса
            currentQuestionNumber++;

            // Если ответ правильный - увеличиваем счёт правильных ответов
            if (guess.equals(correctAnswer)) {
                correctAnswers++;
            }

            // Обновляем отображение номера вопроса
            if (currentQuestionNumber < FLAGS_IN_QUIZ) {
                questionNumberTextView.setText("Question " + (currentQuestionNumber + 1) + " of " + FLAGS_IN_QUIZ);
            }

            if (guess.equals(correctAnswer)) {
                // Правильный ответ
                answerTextView.setText(correctAnswer + " - Correct!");
                answerTextView.setTextColor(getResources().getColor(android.R.color.holo_green_dark));

                // Подсвечиваем правильную кнопку зелёным
                for (Button button : guessButtons) {
                    if (button.getText().toString().equals(correctAnswer)) {
                        button.setBackgroundColor(getResources().getColor(android.R.color.holo_green_light));
                        button.setTextColor(getResources().getColor(android.R.color.white));
                    }
                    button.setEnabled(false);
                }
            } else {
                // Неправильный ответ
                answerTextView.setText("Incorrect! Correct answer is: " + correctAnswer);
                answerTextView.setTextColor(getResources().getColor(android.R.color.holo_red_dark));

                // Подсвечиваем кнопки
                for (Button button : guessButtons) {
                    // Подсвечиваем правильный ответ зелёным
                    if (button.getText().toString().equals(correctAnswer)) {
                        button.setBackgroundColor(getResources().getColor(android.R.color.holo_green_light));
                        button.setTextColor(getResources().getColor(android.R.color.white));
                    }
                    // Подсвечиваем выбранный неправильный ответ красным
                    else if (button.getText().toString().equals(guess)) {
                        button.setBackgroundColor(getResources().getColor(android.R.color.holo_red_light));
                        button.setTextColor(getResources().getColor(android.R.color.white));
                    }
                    button.setEnabled(false);
                }
            }

            // Переход к следующему вопросу через 2 секунды
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    if (currentQuestionNumber < FLAGS_IN_QUIZ && !quizCountriesList.isEmpty()) {
                        loadNextFlag();
                    } else {
                        saveGameResult();
                        showGameCompleteDialog();
                    }
                }
            }, 2000);
        }
    };
}