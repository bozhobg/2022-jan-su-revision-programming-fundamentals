package exercise.ex06.vehicle.catalogue.v1;

import java.util.ArrayList;
import java.util.List;

public class Ex06VehicleCatalogue {

    void main() {
        List<Vehicle> vehicles = readVehiclesData();
        printDataByModelInput(vehicles);
        printAndCalculateAverageHorsePower(vehicles);
    }

    private void printAndCalculateAverageHorsePower(List<Vehicle> vehicles) {
        int carsCounter = 0;
        double carsHorsepower = 0;
        int trucksCounter = 0;
        double trucksHorsepower = 0;

        for (Vehicle v : vehicles) {
            if ("Car".equals(v.getType())) {
                carsCounter++;
                carsHorsepower += v.getHorsePower();
            }

            if ("Truck".equals(v.getType())) {
                trucksCounter++;
                trucksHorsepower += v.getHorsePower();
            }
        }


        double carsAverageHorsepower = carsCounter == 0 ? 0 : carsHorsepower / carsCounter;
        double trucksAverageHorsepower = trucksCounter == 0 ? 0 : trucksHorsepower / trucksCounter;
        IO.println("Cars have average horsepower of: %.2f.".formatted(carsAverageHorsepower));
        IO.println("Trucks have average horsepower of: %.2f.".formatted(trucksAverageHorsepower ));
    }

    private void printDataByModelInput(List<Vehicle> vehicles) {
        String input = IO.readln();

        while (!"Close the Catalogue".equals(input)) {

            for (Vehicle v : vehicles) {
                if (input.equals(v.getModel())) {
                    IO.println(v);
                    break;
                }
            }

            input = IO.readln();
        }
    }

    private List<Vehicle> readVehiclesData() {
        String input = IO.readln();
        List<Vehicle> vehicles = new ArrayList<>();

        while (!"End".equals(input)) {
            String[] split = input.split("\\s+");

            String firstLetter = split[0].substring(0, 1).toUpperCase();
            String type = firstLetter + split[0].substring(1);

            vehicles.add(new Vehicle(type , split[1], split[2], Integer.parseInt(split[3])));

            input = IO.readln();
        }

        return vehicles;
    }
}
