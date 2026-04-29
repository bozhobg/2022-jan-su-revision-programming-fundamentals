void main() {
    int n = Integer.parseInt(IO.readln());
    int[] array = new int[n];

    for (int i = 0; i < n; i++) {
        array[i] = Integer.parseInt(IO.readln());
    }

    for (int r = array.length - 1; r >= 0; r--) {
        System.out.print(array[r]);
        if (r != 0) System.out.print(" ");
    }
}