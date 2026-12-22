package com.example.carsapi.services;

import com.example.carsapi.dao.CarDAO;
import com.example.carsapi.exceptions.CarNotFoundException;
import com.example.carsapi.models.Car;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class CarService
{
    private final CarDAO carDAO;
    private final PhotoService photoService;
    private final MailService mailService;

    public CarService(CarDAO carDAO, PhotoService photoService, MailService mailService) {
        this.carDAO = carDAO;
        this.photoService = photoService;
        this.mailService = mailService;
    }

    public List<Car> findAll() {
        return carDAO.findAll();
    }

    public Car findById(String id) {
        return carDAO.findById(id)
                .orElseThrow(() -> new CarNotFoundException(id));
    }

    public Car save(Car car, MultipartFile photo) {
        car.setId(null);
        car.setPhoto(photoService.save(photo));
        Car saved = carDAO.save(car);
        mailService.send("New car saved", describe(saved));
        return saved;
    }

    public void deleteById(String id) {
        Car car = findById(id);
        carDAO.delete(car);
        photoService.delete(car.getPhoto());
        mailService.send("Car deleted", describe(car));
    }

    public int deleteWeakCars(int minPower) {
        List<Car> weakCars = carDAO.findByPowerLessThan(minPower);

        for (Car car : weakCars) {
            carDAO.delete(car);
            photoService.delete(car.getPhoto());

            mailService.send(
                    "Car automatically deleted",
                    describe(car)
            );
        }

        return weakCars.size();
    }

    public List<Car> findByPower(int power) {
        return carDAO.findByPower(power);
    }

    public List<Car> findByProducer(String producer) {
        return carDAO.findByProducerIgnoreCase(producer);
    }

    private String describe(Car car) {
        return "id: " + car.getId()
                + "\nmodel: " + car.getModel()
                + "\nproducer: " + car.getProducer()
                + "\npower: " + car.getPower()
                + "\nphoto: " + (car.getPhoto() == null ? "none" : car.getPhoto());
    }
}
