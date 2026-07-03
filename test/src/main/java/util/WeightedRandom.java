package util;

import java.util.List;
import java.util.Random;

public class WeightedRandom {

    private static final Random random = new Random();

    public static <T extends Weighted> T pick(List<T> list) {

        if (list == null || list.isEmpty()) {
            return null;
        }

        int totalWeight = 0;

        for (T item : list) {
            totalWeight += item.getWeight();
        }

        int roll = random.nextInt(totalWeight) + 1;

        int current = 0;

        for (T item : list) {

            current += item.getWeight();

            if (roll <= current) {
                return item;
            }
        }

        return null;
    }

}