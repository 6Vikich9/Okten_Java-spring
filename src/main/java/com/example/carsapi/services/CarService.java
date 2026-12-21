package com.example.carsapi.services;

import com.example.carsapi.dao.CarDAO;
import com.example.carsapi.models.Car;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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

    public Optional<Car> findById(int id) {
        return carDAO.findById(id);
    }

    public Car save(Car car)
    {
        car.setId(0);
        return carDAO.save(car);
    }

    public boolean deleteById(int id)
    {
        if (!carDAO.existsById(id))
        {
            return false;
        }
        carDAO.deleteById(id);
        return true;
    }

    public List<Car> findByPower(int power) {
        return carDAO.findByPower(power);
    }

    public List<Car> findByProducer(String producer) {
        return carDAO.findByProducerIgnoreCase(producer);
    }
}
