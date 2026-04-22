void main () {
    int number = Integer.parseInt(IO.readln());
    int sum = 0;

    while (number > 0) {
        sum += number % 10;
        number /= 10;
    }

    System.out.println(sum);
}