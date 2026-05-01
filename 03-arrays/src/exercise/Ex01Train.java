void main() {
    int l = Integer.parseInt(IO.readln());
    String[] train = new String[l];
    int totalPassengers = 0;

    for (int i = 0; i < l; i++) {
        String passengers = IO.readln();
        train[i] = passengers;
        totalPassengers += Integer.parseInt(passengers);
    }

    IO.println(String.join(" ", train));
    IO.println(totalPassengers);
}