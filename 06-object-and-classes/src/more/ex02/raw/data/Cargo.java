package more.ex02.raw.data;

class Cargo {
    private int weight;
    private CargoType cargoType;

    Cargo(int weight, String cargoType) {
        this.weight = weight;
        this.cargoType = CargoType.valueOf(cargoType.toUpperCase());
    }

    int getWeight() {
        return weight;
    }

    CargoType getCargoType() { return cargoType; }
}
