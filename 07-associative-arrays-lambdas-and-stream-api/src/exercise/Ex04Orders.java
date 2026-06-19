package exercise;

import java.util.LinkedHashMap;

class Ex04Orders {

    static class Product {
        private String name;
        private double price;
        private int quantity;

        Product(String name) {
            this.name = name;
        }

        String getName() {
            return this.name;
        }

        double getPrice() {
            return this.price;
        }

        void setPrice(double price) {
            this.price = price;
        }

        int getQuantity() {
            return this.quantity;
        }

        void updateQuantity(int withQuantity) {
            this.quantity += withQuantity;
        }

        String getFormatted() {
            return "%s -> %.2f".formatted(this.getName(), this.getQuantity() * this.getPrice());
        }
    }

    void main() {
        LinkedHashMap<String, Product> products = new LinkedHashMap<>();
        String input = IO.readln();

        while (!"buy".equals(input)) {
            String[] data = input.split("\\s+");
            String productName = data[0];

            products.putIfAbsent(productName, new Product(productName));
            Product product = products.get(productName);
            product.setPrice(Double.parseDouble(data[1]));
            product.updateQuantity(Integer.parseInt(data[2]));

            input = IO.readln();
        }

        products.values().stream()
                .map(Product::getFormatted)
                .forEach(IO::println);
    }
}
