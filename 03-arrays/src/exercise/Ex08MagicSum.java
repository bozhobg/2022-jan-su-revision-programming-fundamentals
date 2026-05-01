void main() {
    int[] array = Arrays.stream(IO.readln().split(" "))
            .mapToInt(Integer::parseInt)
            .toArray();
    int target = Integer.parseInt(IO.readln());

//    unique pairs which sum is equal to the target
//    TODO: optimize size of first and second half parallel arrays (max size)
    int[] firstHalf = new int[array.length];
    int[] secondHalf = new int[array.length];

    int parallelIndex = -1;

    for (int i = 0; i < array.length - 1; i++) {
        int element = array[i];

        for (int j = i + 1; j < array.length; j++) {
            int currentElement = array[j];

            if (element + currentElement == target) {

                if (parallelIndex == -1) {
                    parallelIndex++;
                    firstHalf[parallelIndex] = element;
                    secondHalf[parallelIndex] = currentElement;

                } else {
                    boolean existingPair = false;

                    for (int k = 0; k < parallelIndex; k++) {
                        int first = firstHalf[k];
                        int second = secondHalf[k];

                        if ((element == first && currentElement == second)
                                || (element == second && currentElement == first)) {
                            existingPair = true;
                            break;
                        }
                    }

                    if (!existingPair) {
                        parallelIndex++;
                        firstHalf[parallelIndex] = element;
                        secondHalf[parallelIndex] = currentElement;
                    }
                }
            }
        }
    }

    for (int i = 0; i <= parallelIndex; i++) {
        System.out.printf("%d %d\n", firstHalf[i], secondHalf[i]);;
    }
}