package com.example.carsapi.dao;

import com.example.carsapi.models.Car;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface CarDAO extends MongoRepository<Car, String>
{

    List<Car> findByPower(int power);

    List<Car> findByProducerIgnoreCase(String producer);

    List<Car> findByPowerLessThan(int power);
}
