package exercise.ex07.order.by.age;

class Person {
    private String name;
    private String ID;
    private int age;

    Person(String name, String ID, int age) {
        this.name = name;
        this.ID = ID;
        this.age = age;
    }

    int getAge() {
        return this.age;
    }

    @Override
    public String toString() {
        return "%s with ID: %s is %d".formatted(this.name, this.ID, this.age);
    }
}
