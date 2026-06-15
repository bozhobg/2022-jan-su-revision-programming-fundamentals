package exercise.ex06.vehicle.catalogue.v1;

class Vehicle {

    private String type;
    private String model;
    private String color;
    private int horsePower;

    Vehicle(String type, String model, String color, int horsePower) {
        this.type = type;
        this.model = model;
        this.color = color;
        this.horsePower = horsePower;
    }

    String getType() {
        return this.type;
    }

    String getModel() {
        return this.model;
    }

    String getColor() {
        return this.color;
    }

    int getHorsePower() {
        return this.horsePower;
    }

    @Override
    public String toString() {
        return String.format("""
                Type: %s
                Model: %s
                Color: %s
                Horsepower: %d""", this.getType(), this.getModel(), this.getColor(), this.getHorsePower()
        );
    }
}
