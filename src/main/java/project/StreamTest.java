package project;

import java.util.HashMap;

public class StreamTest {

    public static void test(FrequencyEstimator fe, long scaling, long totalCount, int seed, double errorThreshold,
                            Distribution dist, boolean toPreviewKeys) {
        DataStream ds = new DataStream(scaling, totalCount, dist, seed);
        HashMap<Long, Long> accurateCountMap = new HashMap<>();
        long itemCount = 0;
        long N = 0;
        while (ds.hasNext()) {
            long item = ds.next();
            if (!accurateCountMap.containsKey(item)) {
                itemCount += 1;
            }
            N += 1;
            accurateCountMap.compute(item, (k, v) -> (v == null) ? 1 : v + 1);
            fe.addLong(item, 1);
        }

        long totalError = 0;
        long hugeErrorCount = 0;
        for (long key : accurateCountMap.keySet()) {
            if (toPreviewKeys && key < 100) {
                System.out.println(accurateCountMap.get(key) + " " + fe.estimateCount(key));
            }
            long diff = Math.abs(accurateCountMap.get(key) - fe.estimateCount(key));
            totalError += Math.abs(diff);
            hugeErrorCount += diff > N * errorThreshold ? 1 : 0;
        }
        System.out.println("Total number of items: " + N + ", No. Unique Items: " + accurateCountMap.keySet().size());
        double averageError = (double) totalError / itemCount;
        double fractionOfHugeError = (double) hugeErrorCount / itemCount;
        System.out.println(N * errorThreshold + " " + hugeErrorCount);
        System.out.println("Average Error: " + averageError + "\nFraction of Huge Error: "  + fractionOfHugeError);
    }
}
