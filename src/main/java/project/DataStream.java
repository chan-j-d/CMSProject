package project;

import java.util.Random;

public class DataStream {

    private final long distFactor;
    private final long totalCount;
    private final Random rng;
    private long currentCount;
    private final Distribution dist;

    public DataStream(long distFactor, long totalCount, Distribution dist, int seed) {
        rng = new Random(seed);
        this.distFactor = distFactor;
        this.totalCount = totalCount;
        this.currentCount = 0;
        this.dist = dist;
    }

    public boolean hasNext() {
        return currentCount < totalCount;
    }

    public Long next() {
        long value = 0;
        if (dist == Distribution.SKEW) {
            value = (long) (Math.exp(rng.nextGaussian(0, 3)) * distFactor);
        } else if (dist == Distribution.UNIFORM) {
            value = rng.nextLong(0, distFactor);
        }
        currentCount += 1;
        return value;
    }
}
