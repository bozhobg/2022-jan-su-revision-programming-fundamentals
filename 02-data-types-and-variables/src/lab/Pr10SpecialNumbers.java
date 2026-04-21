void main() {
    int n = Integer.parseInt(IO.readln());

    for (int i = 1; i <= n; i++) {
        int sum = 0;
        int num = i;

        while (num != 0) {
            sum += num % 10;
            num /= 10;
        }

        switch (sum) {
            case 5, 7, 11 -> IO.println(String.format("%d -> True", i));
            default -> IO.println(String.format("%d -> False", i));
        }
    }
}