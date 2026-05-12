void main() {
/*
    6 – 10 characters (inclusive);
    Consists only of letters and digits;
    Have at least 2 digits.
*/

    String input = IO.readln();
    boolean isLengthValid = validateLength(input);
    boolean areLettersValid = validateHasLettersAndDigits(input);
    boolean isDigitsCountValid = validateDigitsCount(input);

    if (isLengthValid && areLettersValid && isDigitsCountValid) {
        IO.println("Password is valid");
    } else {
        if (!isLengthValid) IO.println("Password must be between 6 and 10 characters");
        if (!areLettersValid) IO.println("Password must consist only of letters and digits");
        if (!isDigitsCountValid) IO.println("Must have at least 2 digits");
    }
}

private boolean validateLength(String input) {
    int length = input.length();
    return 6 <= length && length <= 10;
}

private boolean validateHasLettersAndDigits(String input) {
    for (char c : input.toCharArray()) {
        if (!isLowerCase(c) && !isUpperCase(c) && !isDigit(c)) {
            return false;
        }
    }

    return true;
}

private boolean validateDigitsCount(String input) {
    int count = 0;

    for (char c : input.toCharArray()) {
        if (isDigit(c)) count++;
    }

    return count >= 2;
}


static boolean isLowerCase(char c) {
    return (65 <= c && c <= 91);
}

static boolean isUpperCase(char c) {
    return (97 <= c && c <= 122);
}

static boolean isDigit(char c) {
    return (48 <= c && c <= 57);
}
