package com.example.carsapi.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.carsapi.models.Car;
import com.example.carsapi.services.CarService;

import java.util.List;

@RestController
@RequestMapping("/cars")
public class CarController {

    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    // GET /cars
    @GetMapping
    public ResponseEntity<List<Car>> getCars() {
        return new ResponseEntity<>(carService.findAll(), HttpStatus.OK);
    }

    // GET /cars/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Car> getCar(@PathVariable int id) {
        return carService.findById(id)
                .map(car -> new ResponseEntity<>(car, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // POST /cars
    @PostMapping
    public ResponseEntity<Car> saveCar(@RequestBody Car car) {
        return carService.save(car)
                .map(saved -> new ResponseEntity<>(saved, HttpStatus.CREATED))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.CONFLICT));
    }

    // DELETE /cars/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<List<Car>> deleteCar(@PathVariable int id) {
        if (!carService.deleteById(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(carService.findAll(), HttpStatus.OK);
    }

    // GET /cars/power/{value}
    @GetMapping("/power/{value}")
    public ResponseEntity<List<Car>> getCarsByPower(@PathVariable("value") int power) {
        return new ResponseEntity<>(carService.findByPower(power), HttpStatus.OK);
    }

    // GET /cars/producer/{value}
    @GetMapping("/producer/{value}")
    public ResponseEntity<List<Car>> getCarsByProducer(@PathVariable("value") String producer) {
        return new ResponseEntity<>(carService.findByProducer(producer), HttpStatus.OK);
    }
}
