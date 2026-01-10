package project;

import java.util.Random;

public class DataStream {

    private final long maxValue;
    private final long totalCount;
    private long currentValue;
    private final Random rng;

    public DataStream(long maxValue, long totalCount, int seed) {
        rng = new Random(seed);
        this.maxValue = maxValue;
        this.totalCount = totalCount;
        this.currentValue = 0;
    }

    public boolean hasNext() {
        return currentValue < maxValue;
    }

    public Pair<Long, Long> next() {
        long count = (long) (Math.exp(rng.nextGaussian(0, 2)) * totalCount);
        currentValue += 1;
        return new Pair<>(currentValue - 1, count);
    }
}
