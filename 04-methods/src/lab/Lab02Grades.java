void main() {
    /*
    2.00 – 2.99 - "Fail"
    3.00 – 3.49 - "Poor"
    3.50 – 4.49 - "Good"
    4.50 – 5.49 - "Very good"
    5.50 – 6.00 - "Excellent"
    */

    printGrade(Double.parseDouble(IO.readln()));
}

private void printGrade(double grade) {
    String result = "";

    if (2.00 <= grade && grade <= 2.99) {
        result = "Fail";
    } else if (3.00 <= grade && grade <= 3.99) {
        result = "Poor";
    } else if (3.50 <= grade && grade <= 4.49) {
        result = "Good";
    } else if (4.50 <= grade && grade <= 5.49) {
        result = "Very Good";
    } else if (5.50 <= grade && grade <= 6.00) {
        result = "Excellent";
    }

    IO.println(result);
}