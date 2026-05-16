void main() {
    /*
    int[2][2]
    [x, y]
    [x, y]
    * */

    printClosestToOrigin(readPoints());
}

private void printClosestToOrigin(int[][] coordinates) {
    int closestPointRow = getClosestPoint(coordinates);
    System.out.printf(
            "(%s)\n",
            Arrays.stream(coordinates[closestPointRow])
                    .mapToObj(String::valueOf)
                    .collect(Collectors.joining(", "))
    );
}

private int getClosestPoint(int[][] pointsCoordinates) {
    int closestPointRow = -1;
    double minDistance = Double.MAX_VALUE;

    for (int c = 0; c < pointsCoordinates.length; c++) {
        double dist = getDistanceToOrigin(pointsCoordinates[c][0], pointsCoordinates[c][1]);
        if (dist < minDistance) {
            minDistance = dist;
            closestPointRow = c;
        }
    }

    return closestPointRow;
}

private double getDistanceToOrigin(int x, int y) {
    return Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
}

private int[][] readPoints() {
    int[][] points = new int[2][2];

    for (int p = 0; p < points.length; p++) {
        for (int c = 0; c < points[p].length; c++) {
            points[p][c] = Integer.parseInt(IO.readln());
        }
    }

    return points;
}