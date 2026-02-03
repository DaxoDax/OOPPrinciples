package com.example.carcrud.app;

import com.example.carcrud.model.Car;
import com.example.carcrud.model.DieselCar;
import com.example.carcrud.model.ElectricCar;
import com.example.carcrud.repository.CarRepository;
import com.example.carcrud.service.CarService;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        CarService service = new CarService(new CarRepository());
        Scanner sc = new Scanner(System.in);

        while (true) {
            printMenu();
            String choice = sc.nextLine().trim();

            try {
                switch (choice) {
                    case "1" -> addElectric(service, sc);
                    case "2" -> addDiesel(service, sc);
                    case "3" -> listCars(service);
                    case "4" -> getById(service, sc);
                    case "5" -> updateCar(service, sc);
                    case "6" -> deleteCar(service, sc);
                    case "7" -> showFee(service, sc);
                    case "0" -> {
                        System.out.println("Bye!");
                        return;
                    }
                    default -> System.out.println("Nepoznata opcija.");
                }
            } catch (IllegalArgumentException | NoSuchElementException ex) {
                System.out.println("Greška: " + ex.getMessage());
            } catch (Exception ex) {
                System.out.println("Neočekivana greška: " + ex.getClass().getSimpleName() + " - " + ex.getMessage());
            }

            System.out.println();
        }
    }

    private static void printMenu() {
        System.out.println("=== CAR CRUD ===");
        System.out.println("1) Add ElectricCar");
        System.out.println("2) Add DieselCar");
        System.out.println("3) List all");
        System.out.println("4) Get by id");
        System.out.println("5) Update (replace) by id");
        System.out.println("6) Delete by id");
        System.out.println("7) Show registration fee (polymorphism)");
        System.out.println("0) Exit");
        System.out.print("Odabir: ");
    }

    private static void addElectric(CarService service, Scanner sc) {
        long id = readLong(sc, "Id: ");
        String brand = readString(sc, "Brand: ");
        String model = readString(sc, "Model: ");
        int year = readInt(sc, "Year: ");
        int battery = readInt(sc, "Battery kWh: ");

        Car car = new ElectricCar(id, brand, model, year, battery);
        service.add(car);
        System.out.println("Dodano: " + car);
    }

    private static void addDiesel(CarService service, Scanner sc) {
        long id = readLong(sc, "Id: ");
        String brand = readString(sc, "Brand: ");
        String model = readString(sc, "Model: ");
        int year = readInt(sc, "Year: ");
        int engineCc = readInt(sc, "Engine cc: ");

        Car car = new DieselCar(id, brand, model, year, engineCc);
        service.add(car);
        System.out.println("Dodano: " + car);
    }

    private static void listCars(CarService service) {
        System.out.println("=== LIST ===");
        if (service.list().isEmpty()) {
            System.out.println("(prazno)");
            return;
        }
        service.list().forEach(System.out::println);
    }

    private static void getById(CarService service, Scanner sc) {
        long id = readLong(sc, "Id: ");
        Car car = service.get(id);
        System.out.println("Pronađeno: " + car);
    }

    private static void updateCar(CarService service, Scanner sc) {
        long id = readLong(sc, "Id koji mijenjaš: ");
        Car existing = service.get(id);

        System.out.println("Postojeći: " + existing);
        System.out.println("Odaberi novi tip:");
        System.out.println("1) ElectricCar");
        System.out.println("2) DieselCar");
        System.out.print("Tip: ");
        String type = sc.nextLine().trim();

        String brand = readString(sc, "Brand: ");
        String model = readString(sc, "Model: ");
        int year = readInt(sc, "Year: ");

        Car replacement;
        if ("1".equals(type)) {
            int battery = readInt(sc, "Battery kWh: ");
            replacement = new ElectricCar(id, brand, model, year, battery);
        } else if ("2".equals(type)) {
            int engineCc = readInt(sc, "Engine cc: ");
            replacement = new DieselCar(id, brand, model, year, engineCc);
        } else {
            System.out.println("Nepoznat tip, update prekinut.");
            return;
        }

        service.replace(replacement);
        System.out.println("Ažurirano: " + replacement);
    }

    private static void deleteCar(CarService service, Scanner sc) {
        long id = readLong(sc, "Id: ");
        service.remove(id);
        System.out.println("Obrisano (ako je postojalo).");
    }

    private static void showFee(CarService service, Scanner sc) {
        long id = readLong(sc, "Id: ");
        double fee = service.registrationFee(id);
        System.out.println("Registration fee: " + fee);
    }

    // --- input helpers (da izbjegnemo Scanner probleme) ---

    private static String readString(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine();
            if (s != null && !s.trim().isEmpty()) return s.trim();
            System.out.println("Vrijednost ne smije biti prazna.");
        }
    }

    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException ex) {
                System.out.println("Unesi cijeli broj.");
            }
        }
    }

    private static long readLong(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try {
                return Long.parseLong(s);
            } catch (NumberFormatException ex) {
                System.out.println("Unesi cijeli broj (long).");
            }
        }
    }
}
