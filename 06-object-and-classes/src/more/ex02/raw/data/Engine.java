package more.ex02.raw.data;

class Engine {
    private int speed;
    private int power;

    Engine(int speed, int power) {
        this.speed = speed;
        this.power = power;
    }

    int getSpeed() {
        return speed;
    }

    int getPower() {
        return power;
    }
}
