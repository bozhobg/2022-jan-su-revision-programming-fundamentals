void main() {
    String name = IO.readln();
    int age = Integer.parseInt(IO.readln());
    double grade = Double.parseDouble(IO.readln());

    IO.println(String.format(
            "Name: %s, Age: %d, Grade: %.2f"
            , name, age, grade
    ));
}