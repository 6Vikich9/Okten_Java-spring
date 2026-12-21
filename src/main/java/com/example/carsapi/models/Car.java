package com.example.carsapi.models;

import com.fasterxml.jackson.annotation.JsonView;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

@Entity
public class Car
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @PositiveOrZero(message = "id can't be negative")
    @JsonView(Views.Level1.class)
    private int id;

    @NotBlank(message = "model is required")
    @Size(max = 50, message = "model: not more than 50 characters")
    @JsonView(Views.Level3.class)
    private String model;

    @NotBlank(message = "producer is required")
    @Size(min = 2, max = 50, message = "producer: from 2 to 50 characters")
    @JsonView(Views.Level3.class)
    private String producer;

    @Min(value = 1, message = "power: min 1")
    @Max(value = 2000, message = "power: max 2000")
    @JsonView(Views.Level2.class)
    private int power;

    public Car() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getProducer() {
        return producer;
    }

    public void setProducer(String producer) {
        this.producer = producer;
    }

    public int getPower() {
        return power;
    }

    public void setPower(int power) {
        this.power = power;
    }
}
