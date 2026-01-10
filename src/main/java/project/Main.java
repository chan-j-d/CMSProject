package project;

import java.util.HashMap;

public class Main {

    private static final int SEED = 1000;

    public static void main() {
        long maxCount = (long) 1e3;
        long M = (long) 1e4; // number of unique items
        int width = (int) 1e3;
        int depth = 5;
        DataStream ds = new DataStream(M, maxCount, SEED);
        CountMinSketch cms = new CountMinSketch(depth, width, SEED);
        HashMap<Long, Long> accurateCountMap = new HashMap<>();
        long itemCount = 0;
        long N = 0;
        while (ds.hasNext()) {
            Pair<Long, Long> itemCountPair = ds.next();
            long item = itemCountPair.first();
            long count = itemCountPair.second();
            if (!accurateCountMap.containsKey(item)) {
                itemCount += 1;
            }
            N += count;
            accurateCountMap.compute(item, (k, v) -> (v == null) ? count : v + count);
            cms.addLong(item, count);
        }

        long totalError = 0;
        long hugeErrorCount = 0;
        for (long key : accurateCountMap.keySet()) {
            if (key < 100) {
                System.out.println(accurateCountMap.get(key) + " " + cms.estimateCount(key));
            }
            long diff = Math.abs(accurateCountMap.get(key) - cms.estimateCount(key));
            totalError += Math.abs(diff);
            hugeErrorCount += diff > (1.5 * N / width) ? 1 : 0;
        }
        double averageError = (double) totalError / itemCount;
        double fractionOfHugeError = (double) hugeErrorCount / itemCount;
        System.out.println((1.5 * N / width) + " " + hugeErrorCount);
        System.out.println("Average Error: " + averageError + "\nFraction of Huge Error: "  + fractionOfHugeError);
    }
}
