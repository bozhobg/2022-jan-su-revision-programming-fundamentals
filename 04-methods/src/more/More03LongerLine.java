private final int LINES_COUNT = 2;

void main() {
    /*
    int[2][2][2]
    [line][point A][point B]
    [line][aX, aY][bX, bY]
    * */

    printClosestToOrigin(readLines());
}

private void printClosestToOrigin(int[][][] coordinates) {
    int[][] maxLineArr = coordinates[getLongerLineIndex(coordinates)];
    int closestPointIndex = getClosestPointToOrigin(maxLineArr);
    int[] closestPoint = maxLineArr[closestPointIndex];
//    only 2 points in line array
    int furthestPointIndex = Math.abs(closestPointIndex - 1);
    int[] furthestPoint = maxLineArr[furthestPointIndex];

    System.out.printf(
            "(%d, %d)(%d, %d)\n",
            closestPoint[0], closestPoint[1], // A: x, y
            furthestPoint[0], furthestPoint[1] // B: x, y
    );
}


private int getClosestPointToOrigin(int[][] pointsCoordinates) {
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

private int getLongerLineIndex(int[][][] lineCoordinates) {
    int longestLineIndex = -1;
    double maxLength = Double.MIN_VALUE;

    for (int l = 0; l < lineCoordinates.length; l++) {
        double length = getLineLength(lineCoordinates[l]);

        if (maxLength < length) {
            maxLength = length;
            longestLineIndex = l;
        }
    }

    return longestLineIndex;
}

private double getLineLength(int[][] lineCoordinates) {
//    [aX, aY][bX, bY]

    int sideX = getAxialLength(lineCoordinates[0][0], lineCoordinates[1][0]);
    int sideY = getAxialLength(lineCoordinates[0][1], lineCoordinates[1][1]);

    return Math.sqrt(Math.pow(sideX, 2) + Math.pow(sideY, 2));
}

private int getAxialLength(int a, int b) {

    if (a * b < 0) return Math.abs(a) + Math.abs(b);

    return Math.abs(Math.abs(a) - Math.abs(b));
}

private int[][][] readLines() {
    int[][][] lines = new int[LINES_COUNT][2][2];

    for (int l = 0; l < lines.length; l++) {
        for (int p = 0; p < lines[l].length; p++) {
            for (int c = 0; c < lines[l][p].length; c++) {
                lines[l][p][c] = Integer.parseInt(IO.readln());
            }
        }
    }

    return lines;
}
