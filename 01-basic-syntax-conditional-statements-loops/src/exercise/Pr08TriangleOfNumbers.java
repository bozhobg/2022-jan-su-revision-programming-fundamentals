void main() {
    int number = Integer.parseInt(IO.readln());

    for (int i = 1; i <= number; i++) {
        for (int j = 0; j < i; j++) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
}