package more.ex03.car.salesman;

class Car {
    private String model;
    private Engine engine;
    private Integer weight; // optional
    private String color; // optional

    Car(String model, Engine engine) {
        this.model = model;
        this.engine = engine;
    }

//    Car(String model, Engine engine, int weight) {
//        this(model, engine);
//        this.weight = weight;
//    }
//
//    Car(String model, Engine engine, String color) {
//        this(model,engine);
//        this.color = color;
//    }
//
//    Car(String model, Engine engine, int weight, String color) {
//        this(model, engine, weight);
//        this.color = color;
//    }

    String getModel() {
        return model;
    }

    Engine getEngine() {
        return engine;
    }

    Integer getWeight() {
        return weight;
    }

    void setWeight(Integer weight) {
        this.weight = weight;
    }

    String getColor() {
        return color;
    }

    void setColor(String color) {
        this.color = color;
    }

    @Override
    public String toString() {
        return """
                %s:
                  %s
                  Weight: %s
                  Color: %s""".formatted(
                getModel(),
                getEngine(),
                getWeight() == null ? "n/a" : getWeight().toString(),
                getColor() == null ? "n/a" : getColor()
        );
    }
}
