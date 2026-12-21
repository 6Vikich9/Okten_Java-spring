package com.example.carsapi.models;

public class Views
{

    // model, producer
    public interface Level3 {
    }

    // model, producer, power
    public interface Level2 extends Level3 {
    }

    // id, model, producer, power
    public interface Level1 extends Level2 {
    }
}
