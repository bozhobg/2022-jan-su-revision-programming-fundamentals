void main() {
    int n = Integer.parseInt(IO.readln());
    int capacity = 255;

    for (int i = 0; i < n; i++) {
        int quantity = Integer.parseInt(IO.readln());
        if (capacity >= quantity) capacity -= quantity;
        else IO.println("Insufficient capacity");
    }

    IO.println(255 - capacity);
}