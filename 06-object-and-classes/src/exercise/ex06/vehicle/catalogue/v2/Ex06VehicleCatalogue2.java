package exercise.ex06.vehicle.catalogue.v2;

import java.util.ArrayList;
import java.util.List;

public class Ex06VehicleCatalogue2 {

    void main() {
        List<Vehicle> vehicles = readVehicles();
        printDataForModelsInput(vehicles);
        printAverageHorsepower(vehicles);

//        Returns Child class, although list generic type is defined as Parent class, elements are added as new Child instances
//        vehicles.forEach(v -> IO.println(v.getClass()));
    }

    private void printAverageHorsepower(List<Vehicle> vehicles) {
        final String AVERAGE_FORMATTER = "%s have average horsepower of: %.2f.";
        double carsAverage = vehicles.stream()
                .filter(v -> v.getClass().getSimpleName().equals("Car"))
                .mapToDouble(Vehicle::getHorsePower)
                .average()
                .orElse(0.0);
        double trucksAverage = vehicles.stream()
                .filter(v -> v.getClass().getSimpleName().equals("Truck"))
                .mapToDouble(Vehicle::getHorsePower)
                .average()
                .orElse(0.0);

        IO.println(AVERAGE_FORMATTER.formatted("Cars", carsAverage));
        IO.println(AVERAGE_FORMATTER.formatted("Trucks", trucksAverage));
    }

    private void printDataForModelsInput(List<Vehicle> vehicles) {
        String input = IO.readln();

        while (!"Close the Catalogue".equals(input)) {
            for (Vehicle v : vehicles) {
                if (v.getModel().equals(input)) {
//                    TODO: toString() { super.toString() } : parent.getClass() -> gets Child type(as initialized and added to the collections)
//                    IO.println(v.getClass().getSimpleName());
                    IO.println(v);
                    break;
                }
            }

            input = IO.readln();
        }

    }

    private List<Vehicle> readVehicles() {
        List<Vehicle> vehicles = new ArrayList<>();
        String input = IO.readln();

        while (!"End".equals(input)) {
//            {typeOfVehicle} {model} {color} {horsepower}
            String[] split = input.split("\\s+");

            switch (split[0]) {
                case "car":
                    vehicles.add(new Car(split[1], split[2], Integer.parseInt(split[3])));
                    break;
                case "truck":
                    vehicles.add(new Truck(split[1], split[2], Integer.parseInt(split[3])));
                    break;
            }

            input = IO.readln();
        }

        return vehicles;
    }
}
