void main() {

    int firstValue = 1;
    int secondValue = 1001;
    int thirdValue = 10_000;

    IO.println(getPrimitiveTypePattern(firstValue));
    IO.println(getPrimitiveTypePattern(secondValue));
    IO.println(getPrimitiveTypePattern(thirdValue));
}

private String getPrimitiveTypePattern(int value) {
    return switch (value) {
        case 1 -> "int is 1";
        // Preview feature: primitive type pattern
        case int i when i > 1 && i < 10_000 -> "int is greater than 1 and less than 10 000";
        default -> "int is greater than or equal to 10 000";
    };
}