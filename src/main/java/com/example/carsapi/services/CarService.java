package com.example.carsapi.services;

import com.example.carsapi.dao.CarDAO;
import com.example.carsapi.exceptions.CarNotFoundException;
import com.example.carsapi.models.Car;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarService
{

    private final CarDAO carDAO;

    public CarService(CarDAO carDAO) {
        this.carDAO = carDAO;
    }

    public List<Car> findAll() {
        return carDAO.findAll();
    }

    public Car findById(int id) {
        return carDAO.findById(id)
                .orElseThrow(() -> new CarNotFoundException(id));
    }

    public Car save(Car car)
    {
        car.setId(0);
        return carDAO.save(car);
    }

    public void deleteById(int id) {
        carDAO.delete(findById(id));
    }

    public List<Car> findByPower(int power) {
        return carDAO.findByPower(power);
    }

    public List<Car> findByProducer(String producer) {
        return carDAO.findByProducerIgnoreCase(producer);
    }
}
