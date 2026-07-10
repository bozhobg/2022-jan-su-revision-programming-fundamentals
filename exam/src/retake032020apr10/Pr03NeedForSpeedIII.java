package retake032020apr10;

import java.util.LinkedHashMap;
import java.util.Map;

class Pr03NeedForSpeedIII {

    class Car {
        private String name;
        private int mileage;
        private int fuel;

        private Car(String name, int mileage, int fuel) {
            this.name = name;
            this.mileage = mileage;
            this.fuel = fuel;
        }

        private String getName() {
            return name;
        }

        private int getMileage() {
            return mileage;
        }

        private int getFuel() {
            return fuel;
        }

        private void drive(int distance, int fuelNeeded) {
            if (this.fuel < fuelNeeded) {
                IO.println("Not enough fuel to make that ride");
                return;
            }

            IO.println("%s driven for %d kilometers. %d liters of fuel consumed."
                    .formatted(this.name, distance, fuelNeeded));

            this.fuel -= fuelNeeded;
            this.mileage += distance;
        }

        private void refuel(int refuel) {
            int oldFuel = this.fuel;
            this.fuel = Math.min(75, this.fuel + refuel);
            IO.println("%s refueled with %d liters".formatted(this.name, this.fuel - oldFuel));
        }

        private void revert(int km) {
            int newMileage = this.mileage - km;

            if (newMileage < 10_000) {
                this.mileage = 10_000;
            } else {
                this.mileage = newMileage;
                IO.println("%s mileage decreased by %d kilometers"
                        .formatted(this.name, km));
            }
        }

        @Override
        public String toString() {
            return "%s -> Mileage: %d kms, Fuel in the tank: %d lt."
                    .formatted(this.name, this.mileage, this.fuel);
        }
    }

    void main() {
        Map<String, Car> cars = readCars();
        doCommandsOnCars(cars);
        cars.values().stream()
                .map(Car::toString)
                .forEach(IO::println);
    }

    private void doCommandsOnCars(Map<String, Car> cars) {
        String input = IO.readln();

        while (!"Stop".equals(input)) {
            String[] split = input.split(" : ");
            String command = split[0];
            Car car = cars.get(split[1]);

            switch (command) {
                case "Drive":
//                    "Drive : {car} : {distance} : {fuel}":
                    car.drive(Integer.parseInt(split[2]), Integer.parseInt(split[3]));

                    if (car.getMileage() >= 100_000) {
                        IO.println("Time to sell the %s!".formatted(car.getName()));
                        cars.remove(car.getName());
                    }
                    break;

                case "Refuel":
//                    "Refuel : {car} : {fuel}"
                    car.refuel(Integer.parseInt(split[2]));
                    break;

                case "Revert":
//                    "Revert : {car} : {kilometers}":
                    car.revert(Integer.parseInt(split[2]));
                    break;
            }

            input = IO.readln();
        }
    }

    private Map<String, Car> readCars() {
        int carCount = Integer.parseInt(IO.readln());
//        TODO: Are car names unique?
        Map<String, Car> cars = new LinkedHashMap<>();

        for (int c = 0; c < carCount; c++) {
//            "{car}|{mileage}|{fuel}"
            String[] split = IO.readln().split("\\|");
            String name = split[0];
            int mileage = Integer.parseInt(split[1]);
            int fuel = Integer.parseInt(split[2]);

            cars.putIfAbsent(name, new Car(name, mileage, fuel));
        }

        return cars;
    }
}
