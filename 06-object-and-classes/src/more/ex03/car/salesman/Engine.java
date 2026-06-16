package more.ex03.car.salesman;

class Engine {
    private String model;
    private Integer power;
    private Integer displacement; // optional
    private String efficiency; // optional

    Engine(String model, Integer power) {
        this.model = model;
        this.power = power;
    }

//    Engine(String model, int power, int displacement) {
//        this(model, power);
//        this.displacement = displacement;
//    }
//
//    Engine(String model, int power, String efficiency) {
//        this(model, power);
//        this.efficiency = efficiency;
//    }
//
//    Engine(String model, int power, int displacement, String efficiency) {
//        this(model, power, displacement);
//        this.efficiency = efficiency;
//    }

    String getModel() {
        return model;
    }

    Integer getPower() {
        return power;
    }

    Integer getDisplacement() {
        return displacement;
    }

    void setDisplacement(Integer displacement) {
        this.displacement = displacement;
    }

    String getEfficiency() {
        return efficiency;
    }

    void setEfficiency(String efficiency) {
        this.efficiency = efficiency;
    }

    @Override
    public String toString() {
        return """
                %s:
                    Power: %s
                    Displacement: %s
                    Efficiency: %s""".formatted(
                getModel(),
                getPower().toString(),
                getDisplacement() == null ? "n/a" : getDisplacement().toString(),
                getEfficiency() == null ? "n/a" : getEfficiency()
        );
    }
}
