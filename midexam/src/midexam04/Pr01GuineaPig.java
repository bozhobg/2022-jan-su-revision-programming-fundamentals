void main() {
    double food = Double.parseDouble(IO.readln()) * 1000; // kg
    double hay = Double.parseDouble(IO.readln()) * 1000; // kg
    double cover = Double.parseDouble(IO.readln()) * 1000; // kg
    double weight = Double.parseDouble(IO.readln()) * 1000; // kg

    for (int d = 1; d <= 30; d++) {
        food -= 300;
        if (d % 2 == 0) hay -= food * 0.05;
        if (d % 3 == 0) cover -= weight / 3;
        if (food <= 0d || hay <= 0d || cover <= 0d) {
            IO.println("Merry must go to the pet store!");
            return;
        }
    }

    IO.println("Everything is fine! Puppy is happy! Food: %.2f, Hay: %.2f, Cover: %.2f."
            .formatted(food / 1000, hay / 1000, cover / 1000));
}