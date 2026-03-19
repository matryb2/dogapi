package com.example.dogapi;
import retrofit2.Call;
import retrofit2.http.GET;

public interface DogApiService {
        @GET("breeds/image/random/10")
        Call<DogResponse> getRandomDogs();
}