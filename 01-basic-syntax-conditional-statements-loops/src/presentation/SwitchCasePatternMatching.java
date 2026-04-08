private static final String MESSAGE_NOT_A_NUMBER = "Not a number!";

void main() {
    Integer integerNumber = 1;
    Double doubleNumber = 0.01;
    String stringToParse = "313.13";
    String stringUnparsable = "fsafd";

    IO.println(getDoubleUsingSwitch(integerNumber));
    IO.println(getDoubleUsingSwitch(doubleNumber));
    IO.println(getDoubleUsingSwitch(stringToParse));
//    IO.println(getDoubleUsingSwitch(stringUnparsable));

    IO.println(getDoubleUsingSwitchWithGuardedPattern(integerNumber));
    IO.println(getDoubleUsingSwitchWithGuardedPattern(doubleNumber));
    IO.println(getDoubleUsingSwitchWithGuardedPattern(stringToParse));
    IO.println(getDoubleUsingSwitchWithGuardedPattern(stringUnparsable));
    IO.println(getDoubleUsingSwitchWithGuardedPattern(LocalDate.now()));
}

private double getDoubleUsingSwitch(Object o) {
    return switch (o) {
        case Integer i -> i.doubleValue();
        case Double f -> f;
        case String s -> Double.parseDouble(s);
        default -> 0d;
    };
}

private double getDoubleUsingSwitchWithGuardedPattern(Object o) {
    return switch (o) {
        case Integer i -> i.doubleValue();
        case Double d -> d.doubleValue();
        case String s -> {
            try {
                yield Double.parseDouble(s);
            } catch (NumberFormatException e) {
                IO.println(MESSAGE_NOT_A_NUMBER);
                yield 0d;
            }
        }
        default -> {
            IO.println(MESSAGE_NOT_A_NUMBER);
            yield 0d;
        }
    };
}


