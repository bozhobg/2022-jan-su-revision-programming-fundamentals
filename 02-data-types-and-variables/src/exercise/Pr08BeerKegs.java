void main() {

    double largestVolume = 0;
    String largestModel = "";

    int n = Integer.parseInt(IO.readln());

    for (int i = 0; i < n; i++) {
        String model = IO.readln();
        double r = Double.parseDouble(IO.readln());
        int h = Integer.parseInt(IO.readln());
        double volume = Math.PI * Math.pow(r, 2) * h;

        if (volume > largestVolume) {
            largestVolume = volume;
            largestModel = model;
        }
    }

    IO.println(largestModel);
}