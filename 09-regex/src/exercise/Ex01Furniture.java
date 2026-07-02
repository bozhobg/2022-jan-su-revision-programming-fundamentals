package exercise;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class Ex01Furniture {

    void main() {
//        ">>{furniture name}<<{price}!{quantity}"
        final String regex = "(?m)^>>(?<name>.+)<<(?<price>\\d+(?:\\.\\d+)?)!(?<quantity>\\d+)$";
        final Pattern pattern = Pattern.compile(regex); // multiline (?m) at regex start OR Pattern.compile(regex, MULTILINE);
        String input = IO.readln();

        StringBuilder data = new StringBuilder();

        while (!"Purchase".equals(input)) {
            data.append(input).append(System.lineSeparator());
            input = IO.readln();
        }

        Matcher matcher = pattern.matcher(data);
        double sum = 0;
        List<String> purchasedFurniture = new ArrayList<>();

        while (matcher.find()) {
            String name = matcher.group("name");
            double price = Double.parseDouble(matcher.group("price"));
            int quantity = Integer.parseInt(matcher.group("quantity"));
            purchasedFurniture.add(name);
            sum += quantity * price;
        }

        IO.println("""
                Bought furniture:
                %s
                Total money spend: %.2f"""
                .formatted(String.join(System.lineSeparator(), purchasedFurniture), sum));
    }
}
