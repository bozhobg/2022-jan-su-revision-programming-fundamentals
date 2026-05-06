void main() {
    String op = IO.readln();
    int a = Integer.parseInt(IO.readln());
    int b = Integer.parseInt(IO.readln());

    printOpResult(op, a, b);
}

void printOpResult(String op, int a, int b) {
    int result = switch (op) {
        case "add" -> add(a, b);
        case "multiply" -> multiply(a, b);
        case "subtract" -> subtract(a, b);
        case "divide" -> divide(a, b);
        default -> throw new ArithmeticException("Invalid operation!");
    };

    IO.println(result);
}

int add(int a, int b) {return a + b;}

int multiply(int a, int b) {return a * b;}

int subtract(int a, int b) {return a - b;}

int divide(int a, int b) {return a / b;}