package lab;

import com.sun.source.tree.Tree;

import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;

class Lab01CountRealNumbers {

    void main() {
        double[] numbers = Arrays.stream(IO.readln().split("\\s+"))
                .mapToDouble(Double::parseDouble)
                .toArray();
        TreeMap<Double, Integer> numbersCount = new TreeMap<>();

        for (double n : numbers) {
            numbersCount.putIfAbsent(n, 0);
            numbersCount.put(n, numbersCount.get(n) + 1);
        }

        for (Map.Entry<Double, Integer> entry : numbersCount.entrySet()) {
            DecimalFormat df = new DecimalFormat("#.#######");
            IO.println("%s -> %d".formatted(df.format(entry.getKey()), entry.getValue()));
        }
    }
}
