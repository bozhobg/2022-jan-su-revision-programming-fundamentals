void main() {
    int n = Integer.parseInt(IO.readln());
    int bestSnowballSnow = 0;
    int bestSnowballTime = 0;
    int bestSnowballQuality = 0;
    int bestSnowballValue = 0;

    for (int i = 0; i < n; i++) {
        int snowballSnow = Integer.parseInt(IO.readln());
        int snowballTime = Integer.parseInt(IO.readln());
        int snowballQuality = Integer.parseInt(IO.readln());

//        snowballValue = (snowballSnow / snowballTime) ^ snowballQuality
        int snowballValue = Math.powExact((snowballSnow / snowballTime), snowballQuality);
        if (snowballValue >= bestSnowballValue) {
            bestSnowballSnow = snowballSnow;
            bestSnowballTime = snowballTime;
            bestSnowballQuality = snowballQuality;
            bestSnowballValue = snowballValue;
        }
    }

//    output: "{snowballSnow} : {snowballTime} = {snowballValue} ({snowballQuality})"
    IO.println(
            String.format("%d : %d = %d (%d)",
                    bestSnowballSnow, bestSnowballTime, bestSnowballValue, bestSnowballQuality));
}