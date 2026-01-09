package project;

import java.util.Random;

/**
 * Attempt at challenge 2.
 */
public class C2Cms {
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

    public C2Cms(int depth, int startingWidth, int baseThreshold, int widthFactor, int seed) {
        this.depth = depth;
        this.width = startingWidth;
        this.startingWidth = startingWidth;
        this.baseThreshold = threshold;
        this.threshold = baseThreshold;
        this.widthFactor = widthFactor;

        this.table = new long[depth][width];
        this.hashA = new long[depth];
        Random r = new Random(seed);

        for (int i = 0; i < depth; i++) {
            hashA[i] = r.nextInt(Integer.MAX_VALUE);
        }
    }

    public int getDepth() {
        return depth;
    }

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

    public void addLong(long item) {
        addLong(item, 1);
    }

    public void addLong(long item, long count) {
        for (int i = 0; i < depth; i++) {
            table[i][hash(item, i)] += count;
        }

        totalCount += count;
        currentCount += count;
        checkAndUpdateTable();
    }

    private void checkAndUpdateTable() {
        if (currentCount > threshold) {
            long[][] newTable = new long[depth][width * widthFactor];
            for (int i = 0; i < depth; i++) {
                for (int j = 0; j < width; j++) {
                    for (int k = 0; k < widthFactor; k++) {
                        newTable[i][j + k * width] = newTable[i][j];
                    }
                }
            }
            width *= widthFactor;
            table = newTable;
            threshold *= 2;
            currentCount = 0;
        }
    }

    public long estimateCount(long item) {
        long res = Long.MAX_VALUE;
        for (int i = 0; i < depth; i++) {
            res = Math.min(res, table[i][hash(item, i)]);
        }
        return res;
    }
}
