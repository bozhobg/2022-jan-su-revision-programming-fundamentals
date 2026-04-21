void main() {
    String town = IO.readln();
    int population = Integer.parseInt(IO.readln());
    int area = Integer.parseInt(IO.readln());

    IO.println(
            "Town %s has population of %d and area %d square km."
                    .formatted(town, population, area)
    );
}