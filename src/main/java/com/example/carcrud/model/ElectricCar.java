package com.example.carcrud.model;

public class ElectricCar extends Car {

    private int batteryKwh;

    public ElectricCar(long id, String brand, String model, int year, int batteryKwh) {
        super(id, brand, model, year);
        setBatteryKwh(batteryKwh);
    }

    public int getBatteryKwh() {
        return batteryKwh;
    }

    public void setBatteryKwh(int batteryKwh) {
        if (batteryKwh <= 0) {
            throw new IllegalArgumentException("Battery capacity must be greater than 0");
        }
        this.batteryKwh = batteryKwh;
    }

    // POLIMORFIZAM
    @Override
    public double calculateRegistrationFee() {
        return 50 + batteryKwh * 0.5;
    }

    @Override
    public String toString() {
        return "ElectricCar{" +
                "batteryKwh=" + batteryKwh +
                ", " + super.toString() +
                '}';
    }
}
