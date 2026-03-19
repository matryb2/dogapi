package com.example.dogapi;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.squareup.picasso.Picasso;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class MainActivity extends AppCompatActivity {

    private ImageView dogImageView;
    private List<String> dogImages;
    private int currentIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dogImageView = findViewById(R.id.dogImageView);

        Retrofit retrofit = ApiClient.getRetrofitInstance();
        DogApiService dogApiService = retrofit.create(DogApiService.class);

        Call<DogResponse> call = dogApiService.getRandomDogs();
        call.enqueue(new Callback<DogResponse>() {
            @Override
            public void onResponse(Call<DogResponse> call, Response<DogResponse> response) {
                if (response.isSuccessful()) {
                    DogResponse dogResponse = response.body();
                    if (dogResponse != null) {
                        dogImages = dogResponse.getMessage();
                        loadImage(currentIndex);
                    }
                } else {
                    Toast.makeText(MainActivity.this, "Failed to get dog images", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<DogResponse> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });

        findViewById(R.id.nextButton).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (dogImages != null && !dogImages.isEmpty()) {
                    currentIndex = (currentIndex + 1) % dogImages.size();
                    loadImage(currentIndex);
                }
            }
        });

        findViewById(R.id.prevButton).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (dogImages != null && !dogImages.isEmpty()) {
                    currentIndex = (currentIndex - 1 + dogImages.size()) % dogImages.size();
                    loadImage(currentIndex);
                }
            }
        });
    }

    private void loadImage(int index) {
        if (dogImages != null && !dogImages.isEmpty()) {
            String imageUrl = dogImages.get(index);
            Picasso.get().load(imageUrl).into(dogImageView);
            Log.d("DogAPI", "Loading image: " + imageUrl);
        }
    }
}