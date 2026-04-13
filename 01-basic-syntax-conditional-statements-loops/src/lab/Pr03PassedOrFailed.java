void main() {
    double grade = Double.parseDouble(IO.readln());
    if (grade < 3.0) {
        IO.println("Failed!");
    } else {
        IO.println("Passed!");
    };
}