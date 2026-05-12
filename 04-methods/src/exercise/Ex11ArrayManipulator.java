final private Scanner SCANNER = new Scanner(System.in);
private int[] arr;

void main() {
    arr = Arrays.stream(SCANNER.nextLine().split(" "))
            .mapToInt(Integer::parseInt)
            .toArray();

    String input = SCANNER.nextLine();

    while (!"end".equals(input)) {
        String[] commandAndParams = input.split(" ");
        String command = commandAndParams[0];

        switch (command) {
            case "exchange":
                exchange(commandAndParams);
                break;
            case "max", "min":
                printMaxOrMinIndexOfEvenOrOdd(commandAndParams);
                break;
            case "first", "last":
                printCount(commandAndParams);
                break;

        }

        input = SCANNER.nextLine();
    }

    printArr(arr);
}

private void printArr(int[] arr) {

    System.out.printf(
            "[%s]\n",
            Arrays.stream(arr)
                    .mapToObj(String::valueOf)
                    .collect(Collectors.joining(", ")));

}

private void printCount(String[] commandAndParams) {
//    first/last {count} odd/eve

    String command = commandAndParams[0];
    int count = Integer.parseInt(commandAndParams[1]);
    int remainder = "even".equals(commandAndParams[2]) ? 0 : 1;

    if (count > arr.length) {
        System.out.println("Invalid count");
        return;
    }

    String result = "";

    switch (command) {
        case "first":
            printFirst(count, remainder);
            break;
        case "last":
            printLast(count, remainder);
            break;
    }
}

private void printLast(int count, int remainder) {
    int counter = 0;
    String result = "]";

    for (int i = arr.length - 1; i >= 0 && counter < count; i--) {
        int e = arr[i];
        if (e % 2 == remainder) {
            counter++;

            if (counter == 1) result = e + result;
            else result = e + ", " + result;
        }
    }

    result = "[" + result;
    System.out.println(result);
}

private void printFirst(int count, int remainder) {
    int counter = 0;
    String result = "[";

    for (int i = 0; i < arr.length && counter < count; i++) {
        int e = arr[i];
        if (e % 2 == remainder) {
            if (counter != 0) result += ", " + e;
            else result += e;

            counter++;
        }
    }

    result += "]";
    System.out.println(result);
}

private void printMaxOrMinIndexOfEvenOrOdd(String[] commandAndParams) {
    String command = commandAndParams[0];
    String numberType = commandAndParams[1];

    int remainder = numberType.equals("odd") ? 1 : 0;
    System.out.println(findMinAndMaxIndexByRemainder(command, remainder));

}

private String findMinAndMaxIndexByRemainder(String extremity, int remainder) {
    // [min, max]
    String result = "No matches";

    if ("min".equals(extremity)) {
        int minIndex = -1;
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {
            int e = arr[i];

            if (e % 2 == remainder && e < min) {
                min = e;
                minIndex = i;
            }
        }

        if (minIndex > -1) result = "" + minIndex;
    }

    if ("max".equals(extremity)) {
        int maxIndex = -1;
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            int e = arr[i];

            if (e % 2 == remainder && e > max) {
                max = e;
                maxIndex = i;
            }
        }

        if (maxIndex > -1) result = "" + maxIndex;
    }

    return result;
}


private void exchange(String[] commandAndParams) {
    int index = Integer.parseInt(commandAndParams[1]);
    if (index < 0 || index >= arr.length) {
        IO.println("Invalid index");
        return;
    }
//    [1, 2, 3| 4, 5] -> exchange 2 -> result: [4, 5, 0, 0, 0] -> [4, 5, 1, 2, 3]
//    [1, 2, 3, 4, 5|] -> exchange 4 -> result: [0, 0, 0, 0, 0] -> [1, 2, 3, 4 ,5]

    int[] temp = new int[arr.length];
    for (int i = index + 1, t = 0; i < arr.length; i++, t++) {
        temp[t] = arr[i];
    }
    for (int i = index, t = arr.length - 1; i >= 0; i--, t--) {
        temp[t] = arr[i];
    }

    arr = temp;
//    System.out.printf("[%s]", Arrays.stream(arr).mapToObj(String::valueOf).collect(Collectors.joining(", ")));
}