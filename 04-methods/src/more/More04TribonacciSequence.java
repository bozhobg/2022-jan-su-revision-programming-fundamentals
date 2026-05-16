void main() {
//    TODO: recursive solution

    int[] tri = new int[Integer.parseInt(IO.readln())];

    fillTribonacciSequenceArr(tri);
    printTribonacciSequence(tri);
}

private void printTribonacciSequence(int[] tri) {
    System.out.println(
            Arrays.stream(tri)
                    .mapToObj(String::valueOf)
                    .collect(Collectors.joining(" "))
    );
}

private void fillTribonacciSequenceArr(int[] tri) {
    tri[0] = tri[1] = 1;
    tri[2] = 2;

    for (int t = 3; t < tri.length; t++) {
        fillTribonacciNumber(tri, t);
    }
}

private void fillTribonacciNumber(int[] tri, int index) {
    int triSum = 0;
    for (int i = index - 1; i >= index - 3; i--) {
        triSum += tri[i];
    }
    tri[index] = triSum;
}