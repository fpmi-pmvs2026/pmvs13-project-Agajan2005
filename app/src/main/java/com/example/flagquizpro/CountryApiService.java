package com.example.flagquizpro;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;

public interface CountryApiService {

    @GET("all?fields=name,flags")
    Call<List<CountryResponse>> getAllCountries();
}

// Класс для ответа от API
class CountryResponse {
    public Name name;
    public Flags flags;

    class Name {
        public String common;
    }

    class Flags {
        public String png;
    }
}