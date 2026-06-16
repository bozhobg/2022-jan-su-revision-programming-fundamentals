package more.ex02.raw.data;

import java.util.ArrayList;
import java.util.List;

class Ex02RawData {

    void main() {
        //  "<Model> <EngineSpeed> <EnginePower> <CargoWeight> <CargoType>
        //  <Tire1Pressure> <Tire1Age> <Tire2Pressure> <Tire2Age> <Tire3Pressure> <Tire3Age> <Tire4Pressure> <Tire4Age>
        //  Only tire pressure is a double
        int l = Integer.parseInt(IO.readln());
        List<Car> cars = new ArrayList<>();

        for (int i = 0; i < l; i++) {
            String[] data = IO.readln().split("\\s+");
            cars.add(new Car(data));
        }

        CargoType cargoFilter = CargoType.valueOf(IO.readln().toUpperCase());

        switch (cargoFilter) {
            case CargoType.FLAMABLE -> cars.stream()
                    .filter(c -> c.getCargo().getCargoType() == CargoType.FLAMABLE && c.getEngine().getPower() > 250)
                    .forEach(c -> IO.println(c.getModel()));
            case CargoType.FRAGILE -> cars.stream()
                    .filter(c -> {
                        boolean isCargoFragile = c.getCargo().getCargoType() == CargoType.FRAGILE;
                        boolean hasTireUnderPressure = false;

                        for (Tire t : c.getTires()) {
                            if (t.getPressure() < 1.0) {
                                hasTireUnderPressure = true;
                                break;
                            }
                        }

                        return isCargoFragile && hasTireUnderPressure;
                    })
                    .forEach(c -> IO.println(c.getModel()));
        }
    }
}