package com.example.carcrud.service;

import com.example.carcrud.model.Car;
import com.example.carcrud.repository.CarRepository;

import java.util.List;
import java.util.NoSuchElementException;

public class CarService {

    private final CarRepository repo;

    public CarService(CarRepository repo) {
        this.repo = repo;
    }

    public Car add(Car car) {
        return repo.create(car);
    }

    public Car get(long id) {
        return repo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Car not found: " + id));
    }

    public List<Car> list() {
        return repo.findAll();
    }

    public Car replace(Car car) {
        return repo.update(car);
    }

    public void remove(long id) {
        repo.delete(id);
    }

    // POLIMORFIZAM U PRAKSI: poziva se override metoda (EV/Diesel)
    public double registrationFee(long id) {
        Car car = get(id);
        return car.calculateRegistrationFee();
    }
}
