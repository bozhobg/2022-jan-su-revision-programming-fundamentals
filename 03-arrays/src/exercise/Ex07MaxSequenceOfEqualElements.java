void main() {
    int[] array = Arrays.stream(IO.readln().split(" "))
            .mapToInt(Integer::parseInt)
            .toArray();

    int maxSeqEl = 0;
//    TODO: sequence of a single element case
    int maxSeqCount = 0;

    for (int i = 0; i < array.length; i++) {
        int el = array[i];
        int seqCount = 0;

//        next elements sequence
        for (int j = i; j < array.length; j++) {
            int next = array[j];

            if (el == next) {
                seqCount++;
//            move index i = j + 1, for-loop block w/ i-iterations not finished yet, in order to mess up the incrementation
                i = j;
            } else {
                break;
            }
        }

        if (seqCount > maxSeqCount) {
            maxSeqCount = seqCount;
            maxSeqEl = el;
        }
    }

    if (maxSeqCount > 0) {
        for (int i = 0; i < maxSeqCount; i++) {
            IO.print(maxSeqEl + " ");
        }
    }
}