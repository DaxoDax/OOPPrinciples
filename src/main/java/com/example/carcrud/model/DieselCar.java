package com.example.carcrud.model;

public class DieselCar extends Car {

    private int engineCc;

    public DieselCar(long id, String brand, String model, int year, int engineCc) {
        super(id, brand, model, year);
        setEngineCc(engineCc);
    }

    public int getEngineCc() {
        return engineCc;
    }

    public void setEngineCc(int engineCc) {
        if (engineCc <= 0) {
            throw new IllegalArgumentException("Engine capacity must be greater than 0");
        }
        this.engineCc = engineCc;
    }

    // POLIMORFIZAM
    @Override
    public double calculateRegistrationFee() {
        return 120 + (engineCc / 100.0 * 8);
    }

    @Override
    public String toString() {
        return "DieselCar{" +
                "engineCc=" + engineCc +
                ", " + super.toString() +
                '}';
    }
}
