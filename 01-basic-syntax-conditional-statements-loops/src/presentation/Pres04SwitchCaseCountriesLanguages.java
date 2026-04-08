void main() {
    String country = IO.readln("Country: ");

//    String result = getFromEnhancedSwitch(country);
//    IO.println(result);

    printFromStandardSwitch(country);
}

private void printFromStandardSwitch(String country) {
    switch (country) {
        case "England":
        case "USA":
            IO.println("English");
        case "Spain":
        case "Argentina":
        case "Mexico":
            IO.println("Spanish");
        default:
            IO.println("unknown");
            break; // advised: break after default clause, prevent breaking of code
    }
}

private static String getFromEnhancedSwitch(String country) {
    return switch (country) {
        case "England", "USA" -> "English";
        case "Spain", "Argentina", "Mexico" -> "Spanish";
        default -> "unknown";
    };
}
