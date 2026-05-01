void main() {
    int[] array = Arrays.stream(IO.readln().split((" ")))
            .mapToInt(Integer::parseInt)
            .toArray();

    String result = "";

    for (int i = 0; i < array.length; i++) {
        int e = array[i];
        boolean isTop = true;

        for (int j = i + 1; j < array.length; j++) {
            if (e < array[j]) {
                isTop = false;
                break;
            }
        }

        if (isTop) {
            result += e + " ";
        }
    }

    IO.println(result);
}