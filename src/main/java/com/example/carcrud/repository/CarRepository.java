package com.example.carcrud.repository;

import com.example.carcrud.model.Car;

import java.util.*;

public class CarRepository {

    private final Map<Long, Car> storage = new HashMap<>();

    // CREATE
    public Car create(Car car) {
        if (storage.containsKey(car.getId())) {
            throw new IllegalArgumentException("Car with id " + car.getId() + " already exists");
        }
        storage.put(car.getId(), car);
        return car;
    }

    // READ (by id)
    public Optional<Car> findById(long id) {
        return Optional.ofNullable(storage.get(id));
    }

    // READ (all)
    public List<Car> findAll() {
        return new ArrayList<>(storage.values());
    }

    // UPDATE (replace)
    public Car update(Car car) {
        if (!storage.containsKey(car.getId())) {
            throw new NoSuchElementException("Car with id " + car.getId() + " not found");
        }
        storage.put(car.getId(), car);
        return car;
    }

    // DELETE
    public void delete(long id) {
        storage.remove(id);
    }

    public boolean exists(long id) {
        return storage.containsKey(id);
    }
}
