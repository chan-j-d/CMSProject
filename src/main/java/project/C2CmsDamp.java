package project;

import java.util.Random;

/**
 * Tried out various damping functions on expanding the table.
 * None of them give better errors than without damping.
 */
public class C2CmsDamp implements FrequencyEstimator {
    private static final long PRIME_MODULUS = (1L << 31) - 1;

    private final int depth;
    private int width;
    private final int startingWidth;
    private final int baseThreshold;
    private int threshold;
    private long[][] table;
    private final long[] hashA;
    private final int widthFactor;
    private long totalCount;
    private long currentCount;
    private final int maxWidth;

    public C2CmsDamp(int depth, int startingWidth, int baseThreshold, int widthFactor, int maxWidth, int seed) {
        this.depth = depth;
        this.width = startingWidth;
        this.startingWidth = startingWidth;
        this.baseThreshold = threshold;
        this.threshold = baseThreshold;
        this.widthFactor = widthFactor;
        this.maxWidth = maxWidth;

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

    public int getStartingWidth() {
        return startingWidth;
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
        currentCount += count;
        checkAndUpdateTable();
    }

    private void checkAndUpdateTable() {
        if (width > maxWidth) {
            return;
        }
        if (currentCount > threshold) {
            long[][] newTable = new long[depth][width * widthFactor];
            for (int i = 0; i < depth; i++) {
                for (int j = 0; j < width; j++) {
                    for (int k = 0; k < widthFactor; k++) {
                        newTable[i][j + k * width] = table[i][j] / widthFactor;
                    }
                }
            }
            width *= widthFactor;
            table = newTable;
            threshold *= 2;
            currentCount = 0;
        }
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
