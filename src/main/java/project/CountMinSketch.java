package project;

import java.util.Random;

/**
 * Not an original implementation.
 * I copied the implementation from the following repository to speed things up.
 * https://github.com/apache/spark/blob/v4.1.0/common/sketch/src/main/java/org/apache/spark/util/sketch/CountMinSketchImpl.java
 */
public class CountMinSketch implements FrequencyEstimator {
    private static final long PRIME_MODULUS = (1L << 31) - 1;

    private final int depth;
    private final int width;
    private final long[][] table;
    private final long[] hashA;
    private long totalCount;

    public CountMinSketch(int depth, int width, int seed) {
        this.depth = depth;
        this.width = width;

        this.table = new long[depth][width];
        this.hashA = new long[depth];
        Random r = new Random(seed);

        for (int i = 0; i < depth; i++) {
            hashA[i] = r.nextInt(Integer.MAX_VALUE);
        }
    }

    @Override
    public int getDepth() {
        return depth;
    }

    @Override
    public int getWidth() {
        return width;
    }

    private int hash(long item, int count) {
        long hash = hashA[count] * item;
        hash += hash >> 32;
        hash &= PRIME_MODULUS;
        return ((int) hash) % width;
    }

    @Override
    public void addLong(long item) {
        addLong(item, 1);
    }

    @Override
    public void addLong(long item, long count) {
        for (int i = 0; i < depth; i++) {
            table[i][hash(item, i)] += count;
        }

        totalCount += count;
    }

    @Override
    public long estimateCount(long item) {
        long res = Long.MAX_VALUE;
        for (int i = 0; i < depth; i++) {
            res = Math.min(res, table[i][hash(item, i)]);
        }
        return res;
    }
}
