void main() {
    int a = Integer.parseInt(IO.readln());
    int b = Integer.parseInt(IO.readln());
    int c = Integer.parseInt(IO.readln());

    IO.println(subtract(sum(a,b), c));
}

int sum(int... sumElements) {
    int sum = 0;
    for (int e : sumElements) sum += e;

    return sum;
}

int subtract(int subtractFrom, int subtractWith) {
    return subtractFrom - subtractWith;
}