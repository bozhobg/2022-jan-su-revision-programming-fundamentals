void main() {
    int l = Integer.parseInt(IO.readln());
    int[] zigArr = new int[l];
    int[] zagArr = new int[l];

    for (int i = 0; i < l; i++) {
        int[] inputIntArr = Arrays.stream(IO.readln().split(" "))
                .mapToInt(Integer::parseInt)
                .toArray();

        if (i % 2 == 0) {
            zigArr[i] = inputIntArr[0];
            zagArr[i] = inputIntArr[1];
        } else {
            zigArr[i] = inputIntArr[1];
            zagArr[i] = inputIntArr[0];
        }
    }

    IO.println(Arrays.stream(zigArr)
            .mapToObj(String::valueOf)
            .collect(Collectors.joining(" ")));
    IO.println(Arrays.stream(zagArr)
            .mapToObj(String::valueOf)
            .collect(Collectors.joining(" ")));
}