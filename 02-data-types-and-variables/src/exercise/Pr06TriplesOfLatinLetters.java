void main() {
    int n = Integer.parseInt(IO.readln());
    char start = 97;

    for (int i = 0; i < n; i++) {
        for (int j = 0; j < n; j++) {
            for (int k = 0; k < n; k++) {
                /*
                IO.println(
                        "" + // to specify it's a string not a numerical operation
                        ((char) (start + i)) +
                        ((char) (start + j)) +
                        ((char) (start + k))
                );
                */

                System.out.printf("%c%c%c\n", start + i, start + j, start + k);
            }
        }
    }

}