package more.ex02.raw.data;

class Tire {
    private int age;
    private double pressure;

    Tire(double pressure, int age) {
        this.pressure = pressure;
        this.age = age;
    }

    int getAge() {
        return age;
    }

    double getPressure() {
        return pressure;
    }
}
