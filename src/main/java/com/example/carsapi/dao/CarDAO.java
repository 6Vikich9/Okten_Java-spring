package com.example.carsapi.dao;

import com.example.carsapi.models.Car;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CarDAO extends JpaRepository<Car, Integer>
{

    List<Car> findByPower(int power);

    List<Car> findByProducerIgnoreCase(String producer);
}
