package com.example.carsapi.services;

import org.springframework.stereotype.Service;
import com.example.carsapi.models.Car;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Зберігає автівки в колекції в пам'яті (БД не використовується).
 */
@Service
public class CarService {

    private final List<Car> cars = new ArrayList<>();

    public CarService() {
        cars.add(new Car(1, "Model S", "Tesla", 670));
        cars.add(new Car(2, "Golf", "Volkswagen", 150));
        cars.add(new Car(3, "M3", "BMW", 510));
        cars.add(new Car(4, "Octavia", "Skoda", 150));
    }

    public List<Car> findAll() {
        return new ArrayList<>(cars);
    }

    public Optional<Car> findById(int id) {
        return cars.stream().filter(car -> car.getId() == id).findFirst();
    }

    /**
     * Додає автівку. Якщо id не передали (0), присвоює наступний вільний.
     *
     * @return збережена автівка, або empty, якщо автівка з таким id вже існує
     */
    public Optional<Car> save(Car car) {
        if (car.getId() == 0) {
            car.setId(nextId());
        } else if (findById(car.getId()).isPresent()) {
            return Optional.empty();
        }
        cars.add(car);
        return Optional.of(car);
    }

    public boolean deleteById(int id) {
        return cars.removeIf(car -> car.getId() == id);
    }

    public List<Car> findByPower(int power) {
        return cars.stream()
                .filter(car -> car.getPower() == power)
                .collect(Collectors.toList());
    }

    public List<Car> findByProducer(String producer) {
        return cars.stream()
                .filter(car -> car.getProducer() != null && car.getProducer().equalsIgnoreCase(producer))
                .collect(Collectors.toList());
    }

    private int nextId() {
        return cars.stream().mapToInt(Car::getId).max().orElse(0) + 1;
    }
}
