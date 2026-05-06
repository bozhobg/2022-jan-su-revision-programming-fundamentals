void main() {
    int rows = Integer.parseInt(IO.readln());

    int[] prevRow = {1};
    System.out.println(1);
    int[] row;

    for (int r = 2; r <= rows; r++) {
        row = new int[r];
        for (int i = 0; i < row.length; i++) {
            int topLeftIndex = i - 1;
            int topLeft = topLeftIndex < 0 ? 0 : prevRow[topLeftIndex];
            int topRight = i >= prevRow.length ? 0 : prevRow[i];
            row[i] = topLeft + topRight;
        }

        System.out.println(Arrays.stream(row).mapToObj(String::valueOf).collect(Collectors.joining(" ")));
        prevRow = row;
    }
}