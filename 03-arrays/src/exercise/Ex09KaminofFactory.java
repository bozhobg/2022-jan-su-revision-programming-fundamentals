void main() {
//    TODO: check against judge
    int seqLength = Integer.parseInt(IO.readln());
    String input = IO.readln();

    int[] bestSeq = new int[seqLength];
    int bestSampleIndex = 0;
    int sampleIndexCounter = 0;
//    1. subsequence of ones
    int bestSeqCount = 0;
//    2. equal 1. leftmost index
    int bestLeftmostIndex = -1;
//    3. equal 1. and 2. total sum of sequence
    int bestSum = 0;

    while (!"Clone them!".equals(input)) {
        int[] seq = Arrays.stream(input.split("!"))
                .mapToInt(Integer::parseInt)
                .toArray();
        sampleIndexCounter++;

        int currentBestSeqCount = 0;
        int currentLeftmostIndex = -1;
        int currentSum = 0;

        for (int i = 0; i < seqLength; i++) {
            int start = seq[i];
            int seqCount = 0;
            currentSum += start;

            if (start == 0) continue;

            for (int j = i + 1; j < seqLength; j++) {
                int next = seq[j];

                if (next != 1) break;

                seqCount++;
            }

            if (seqCount > currentBestSeqCount) {
                currentBestSeqCount = seqCount;
                currentLeftmostIndex = i;
            }
        }

        boolean isCurrentBest = false;

        if (currentBestSeqCount > bestSeqCount) {
            isCurrentBest = true;
        } else if (currentBestSeqCount == bestSeqCount && bestLeftmostIndex > currentLeftmostIndex) {
            isCurrentBest = true;
        } else if (currentBestSeqCount == bestSeqCount && bestLeftmostIndex == currentLeftmostIndex && currentSum > bestSum) {
            isCurrentBest = true;
        }

        if (isCurrentBest) {
            bestSeqCount = currentBestSeqCount;
            bestLeftmostIndex = currentLeftmostIndex;
            bestSum = currentSum;
            bestSampleIndex = sampleIndexCounter;

            for (int i = 0; i < seqLength; i++) {
                bestSeq[i] = seq[i];
            }
        }

        input = IO.readln();
    }

    System.out.printf("""
                    Best DNA sample %d with sum: %d.
                    %s""",
            bestSampleIndex,
            bestSum,
            Arrays.stream(bestSeq).mapToObj(String::valueOf).collect(Collectors.joining(" ")));
}