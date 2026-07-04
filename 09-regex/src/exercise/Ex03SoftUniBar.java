package exercise;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class Ex03SoftUniBar {

    void main() {
//        %{Name}%<{product}>|{count}|{price}$
        String data = readData();
        String regex =
                ".*%(?<customer>[A-Z][a-z]+)%.*<(?<product>\\w+)>.*\\|(?<quantity>\\d+)\\|.*?(?<price>\\d+(?:\\.\\d+)?)\\$";
//        {customerName}: {product} - {totalPrice}
        String formatterCustomer = "%s: %s - %.2f";
//        Total income: {income}
        String formatterTotal = "Total income: %.2f";

        Pattern pattern = Pattern.compile(regex, Pattern.MULTILINE);
        Matcher matcher = pattern.matcher(data);
        Map<String, Double> customersTotal = new HashMap<>();

        while (matcher.find()) {
            String customer = matcher.group("customer");
            String product = matcher.group("product");
            int quantity = Integer.parseInt(matcher.group("quantity"));
            double price = Double.parseDouble(matcher.group("price"));

            customersTotal.merge(customer, quantity * price, Double::sum);
            IO.println(formatterCustomer.formatted(customer, product, price * quantity));
        }

        IO.println(formatterTotal.formatted(
                customersTotal.values().stream()
                        .mapToDouble(Double::valueOf)
                        .sum())
        );
    }

    private String readData() {
        StringBuilder data = new StringBuilder();
        String input = IO.readln();
        while (!"end of shift".equals(input)) {
            data.append(input).append(System.lineSeparator());
            input = IO.readln();
        }
        return data.toString();
    }
}
