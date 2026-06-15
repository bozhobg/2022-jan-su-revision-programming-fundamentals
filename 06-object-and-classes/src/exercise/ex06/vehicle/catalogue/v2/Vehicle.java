package exercise.ex06.vehicle.catalogue.v2;

class Vehicle {

    private String model;
    private String color;
    private int horsePower;

    Vehicle(String model, String color, int horsePower) {
        this.model = model;
        this.color = color;
        this.horsePower = horsePower;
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
                Horsepower: %d""", this.getClass().getSimpleName(), this.getModel(), this.getColor(), this.getHorsePower()
        );
    }
}
