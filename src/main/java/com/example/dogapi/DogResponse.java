package com.example.dogapi;

import java.util.List;

public class DogResponse {
    private List<String> message;

    public List<String> getMessage() {
        return message;
    }

    public void setMessage(List<String> message) {
        this.message = message;
    }
}