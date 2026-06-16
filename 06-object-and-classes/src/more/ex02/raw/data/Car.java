package more.ex02.raw.data;


class Car {
    private String model;
    private Engine engine;
    private Cargo cargo;
    private Tire[] tires;

    private Car() {
        tires = new Tire[4];
    }

    Car(String[] data) {
        //  "<Model> <EngineSpeed> <EnginePower> <CargoWeight> <CargoType>
        //  <Tire1Pressure> <Tire1Age> <Tire2Pressure> <Tire2Age> <Tire3Pressure> <Tire3Age> <Tire4Pressure> <Tire4Age>
        //  Only tire pressure is a double
        this();
        this.model = data[0];

        this.engine = new Engine(
                Integer.parseInt(data[1]),
                Integer.parseInt(data[2])
        );

        this.cargo = new Cargo(Integer.parseInt(data[3]), data[4]);

        for (int t = 0; t < 4; t++) {
            tires[t] = new Tire(
                    Double.parseDouble(data[5 + t * 2]),
                    Integer.parseInt(data[5 + t * 2 + 1])
            );
        }
    }

    private Car(String model, Engine engine, Cargo cargo, Tire[] tires) {
        this();
        this.model = model;
        this.engine = engine;
        this.cargo = cargo;
        this.tires = tires;
    }

    String getModel() {
        return model;
    }

    Engine getEngine() {
        return engine;
    }

    Cargo getCargo() {
        return cargo;
    }

    Tire[] getTires() {
        return tires;
    }
}