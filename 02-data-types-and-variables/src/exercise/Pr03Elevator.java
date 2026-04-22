void main() {
    int people = Integer.parseInt(IO.readln());
    int capacity = Integer.parseInt(IO.readln());

    // cast to double on of the integers in the division to result in double
    double courses = people / (double) capacity;

//    System.out.printf("%.0f", Math.ceil(courses));
    IO.println((int) Math.ceil(courses));
}