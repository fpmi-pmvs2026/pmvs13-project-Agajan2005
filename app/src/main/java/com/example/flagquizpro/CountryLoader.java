package com.example.flagquizpro;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class CountryLoader {

    private static final String BASE_URL = "https://restcountries.com/v3.1/";
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    public interface CountriesCallback {
        void onSuccess(List<Country> countries);
        void onError(String error);
    }

    public void loadCountries(CountriesCallback callback) {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        CountryApiService apiService = retrofit.create(CountryApiService.class);

        apiService.getAllCountries().enqueue(new Callback<List<CountryResponse>>() {
            @Override
            public void onResponse(Call<List<CountryResponse>> call, Response<List<CountryResponse>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Country> countries = new ArrayList<>();
                    for (CountryResponse cr : response.body()) {
                        if (cr.flags != null && cr.flags.png != null && cr.name != null) {
                            Country country = new Country();
                            country.name = cr.name.common;
                            country.flagUrl = cr.flags.png;
                            countries.add(country);
                        }
                    }
                    mainHandler.post(() -> callback.onSuccess(countries));
                } else {
                    mainHandler.post(() -> callback.onError("Response error"));
                }
            }

            @Override
            public void onFailure(Call<List<CountryResponse>> call, Throwable t) {
                mainHandler.post(() -> callback.onError(t.getMessage()));
            }
        });
    }
}