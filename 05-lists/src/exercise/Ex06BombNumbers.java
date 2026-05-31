void main() {
    List<Integer> nums = Arrays.stream(IO.readln().split(" "))
            .map(Integer::parseInt)
            .collect(Collectors.toList());
    String[] input = IO.readln().split(" ");
    Integer num = Integer.valueOf(input[0]);
    int power = Integer.parseInt(input[1]);

    while (nums.contains(num)) {
        int index = nums.indexOf(num);
        int start = Math.max(index - power, 0);
        int end = Math.min(index + power, nums.size() - 1);

        for (int c = 0; c < end - start + 1; c++) nums.remove(start);
    }

    Integer sum = 0;
    for (Integer n : nums) sum += n;

    IO.println(sum);
}