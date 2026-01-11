package project;

import java.util.HashMap;

import static project.Distribution.SKEW;
import static project.Distribution.UNIFORM;

public class Main {

    private static final int SEED = 77;

    public static void main() {
        long totalCount = (long) 1e8;
        long distFactor = (long) 100; // relates to number of unique items
        int width = (int) 1e5;
        int depth = 1;
        Distribution dist = SKEW;
        double errorThreshold = Math.exp(1) / width;
        CountMinSketch cms = new CountMinSketch(depth, width, SEED);
        StreamTest.test(cms, distFactor, totalCount, SEED, errorThreshold, dist, true);
        C2Cms c2cms = new C2Cms(depth, (int) 1e2, (int) 1e4, 4, width, SEED);
        StreamTest.test(c2cms, distFactor, totalCount, SEED, errorThreshold, dist, true);
        System.out.println("Final Width: " + c2cms.getWidth());
    }
}
