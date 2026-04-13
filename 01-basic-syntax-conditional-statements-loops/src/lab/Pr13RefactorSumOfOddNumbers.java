void main() {
    Scanner sc = new Scanner(System.in);
    int n = Integer.parseInt(sc.nextLine());
    int sum = 0;
    for (int i = 0; i < n; i++) {
        int nextOdd = 2 * i + 1;
        System.out.println(nextOdd);
        sum += nextOdd;
    }
    System.out.printf("Sum: %d%n", sum);
}