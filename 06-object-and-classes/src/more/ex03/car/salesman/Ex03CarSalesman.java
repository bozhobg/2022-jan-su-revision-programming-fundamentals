package more.ex03.car.salesman;

import java.util.ArrayList;
import java.util.List;

public class Ex03CarSalesman {
    void main() {
        List<Engine> engines = readEngines(Integer.parseInt(IO.readln()));
        List<Car> cars = readCars(Integer.parseInt(IO.readln()), engines);

        cars.forEach(IO::println);
    }

    private List<Car> readCars(int carsCount, List<Engine> engines) {
        List<Car> cars = new ArrayList<>();

        for (int c = 0; c < carsCount; c++) {
//            {Model} {Engine} {Weight} {Color}
            String[] data = IO.readln().split("\\s+");
            Engine engine = getEngine(engines, data[1]);

            Car car = new Car(data[0], engine);

            if (data.length == 3) {
                try {
                    Integer weight = Integer.valueOf(data[2]);
                    car.setWeight(weight);
                } catch (NumberFormatException exc) {
                    car.setColor(data[2]);
                }
            } else if (data.length > 3) {
                car.setWeight(Integer.valueOf(data[2]));
                car.setColor(data[3]);
            }

            cars.add(car);
        }

        return cars;
    }

    private Engine getEngine(List<Engine> engines, String model) {

        return engines.stream()
                .filter(e -> model.equals(e.getModel()))
                .findFirst()
                .orElseThrow();
    }

    private List<Engine> readEngines(int enginesCount) {
        List<Engine> engines = new ArrayList<>();

        for (int e = 0; e < enginesCount; e++) {
//            {Model} {Power} {Displacement} {Efficiency}

            String[] data = IO.readln().split("\\s+");
            Engine engine = new Engine(data[0], Integer.parseInt(data[1]));

            if (data.length == 3) {
                try {
                    Integer displacement = Integer.valueOf(data[2]);
                    engine.setDisplacement(displacement);
                } catch (NumberFormatException exc) {
                    engine.setEfficiency(data[2]);
                }
            } else if (data.length > 3) {
                engine.setDisplacement(Integer.valueOf(data[2]));
                engine.setEfficiency(data[3]);
            }

            engines.add(engine);
        }

        return engines;
    }
}