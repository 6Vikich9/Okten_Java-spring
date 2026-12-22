package com.example.carsapi.models;

import com.fasterxml.jackson.annotation.JsonView;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Document(collection = "cars")
public class Car {
    @Id
    @JsonView(Views.Level1.class)
    private String id;

    @NotBlank(message = "model is required")
    @Size(min = 2, max = 50, message = "model: 2 to 50 characters")
    @JsonView(Views.Level3.class)
    private String model;

    @NotBlank(message = "producer is required")
    @Size(min = 2, max = 50, message = "producer: 2 to 50 characters")
    @JsonView(Views.Level3.class)
    private String producer;

    @Min(value = 1, message = "power: minimum is 1")
    @Max(value = 2000, message = "power: maximum is 2000")
    @JsonView(Views.Level2.class)
    private int power;

    @JsonView(Views.Level1.class)
    private String photo;

    public Car() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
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

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }
}
