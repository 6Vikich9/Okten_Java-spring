package com.example.carsapi.controllers;

import com.example.carsapi.models.Car;
import com.example.carsapi.models.Views;
import com.example.carsapi.services.CarService;
import com.fasterxml.jackson.annotation.JsonView;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.validation.annotation.Validated;

import java.util.List;

@RestController
@RequestMapping("/cars")
@Validated

public class CarController
{

    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping
    @JsonView(Views.Level3.class)
    public ResponseEntity<List<Car>> getCars() {
        return new ResponseEntity<>(carService.findAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @JsonView(Views.Level1.class)
    public ResponseEntity<Car> getCar(@PathVariable String id) {
        return new ResponseEntity<>(carService.findById(id), HttpStatus.OK);
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @JsonView(Views.Level1.class)
    public ResponseEntity<Car> saveCarWithPhoto(@RequestPart("car") @Valid Car car,
                                                @RequestPart(value = "photo", required = false) MultipartFile photo) {
        return new ResponseEntity<>(carService.save(car, photo), HttpStatus.CREATED);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @JsonView(Views.Level1.class)
    public ResponseEntity<Car> saveCar(@RequestBody @Valid Car car) {
        return new ResponseEntity<>(carService.save(car, null), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCar(@PathVariable String id) {
        carService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/power/{value}")
    @JsonView(Views.Level2.class)
    public ResponseEntity<List<Car>> getCarsByPower(@PathVariable("value") @Positive int power) {
        return new ResponseEntity<>(carService.findByPower(power), HttpStatus.OK);
    }

    @GetMapping("/producer/{value}")
    @JsonView(Views.Level2.class)
    public ResponseEntity<List<Car>> getCarsByProducer(@PathVariable("value") String producer) {
        return new ResponseEntity<>(carService.findByProducer(producer), HttpStatus.OK);
    }
}
