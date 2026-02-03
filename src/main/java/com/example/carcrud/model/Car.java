package com.example.carcrud.model;

// ovo je bazna klasa koja nam sluzi da nju nasljedjuju (inheritance) ostale klase
public abstract class Car {

    // ENKAPSULACIJA: privatna polja
    private long id;
    private String brand;
    private String model;
    private int year;

    // Konstruktor
    protected Car(long id, String brand, String model, int year) {
        setId(id);
        setBrand(brand);
        setModel(model);
        setYear(year);
    }

    // GETTERI (kontrolirani pristup)
    public long getId() {
        return id;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    // SETTERI s validacijom
    public void setId(long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Id must be greater than 0");
        }
        this.id = id;
    }

    public void setBrand(String brand) {
        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Brand is required");
        }
        this.brand = brand;
    }

    public void setModel(String model) {
        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException("Model is required");
        }
        this.model = model;
    }

    public void setYear(int year) {
        if (year < 1886) {
            throw new IllegalArgumentException("Year must be >= 1886");
        }
        this.year = year;
    }

    // POLIMORFIZAM: svaka izvedena klasa ima svoju implementaciju
    public abstract double calculateRegistrationFee();

    @Override
    public String toString() {
        return "Car{" +
                "id=" + id +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", year=" + year +
                '}';
    }
}
