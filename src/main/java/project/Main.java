package project;

import static project.Distribution.SKEW;
import static project.Distribution.UNIFORM;

public class Main {

    private static final int SEED = 77;

    public static void main() {
        long totalCount = (long) (1e5);
        long distFactor = (long) 100; // relates to number of unique items
        int width = (int) 1e5;
        int depth = 5;
        Distribution dist = SKEW;
        double errorThresholdFactor = Math.exp(1);
        CountMinSketch cms = new CountMinSketch(depth, width, SEED);
        StreamTest.test(cms, distFactor, totalCount, SEED, errorThresholdFactor, dist, true);
        C2Cms c2cms = new C2Cms(depth, (int) 1e2, (int) (1e2), 2, 2, width, SEED);
        StreamTest.test(c2cms, distFactor, totalCount, SEED, errorThresholdFactor, dist, true);
        System.out.println("Final Width: " + c2cms.getWidth());
        c2cms = new C2Cms(depth, (int) 1e2, (int) (1e2), 2, 4, width, SEED);
        StreamTest.test(c2cms, distFactor, totalCount, SEED, errorThresholdFactor, dist, true);
        System.out.println("Final Width: " + c2cms.getWidth());
        c2cms = new C2Cms(depth, (int) 1e2, (int) (1e1), 2, 2, width, SEED);
        StreamTest.test(c2cms, distFactor, totalCount, SEED, errorThresholdFactor, dist, true);
        System.out.println("Final Width: " + c2cms.getWidth());
        c2cms = new C2Cms(depth, (int) 1e2, (int) (1e1), 2, 4, width, SEED);
        StreamTest.test(c2cms, distFactor, totalCount, SEED, errorThresholdFactor, dist, true);
        System.out.println("Final Width: " + c2cms.getWidth());
        c2cms = new C2Cms(depth, (int) 1e2, (int) (1e3), 2, 2, width, SEED);
        StreamTest.test(c2cms, distFactor, totalCount, SEED, errorThresholdFactor, dist, true);
        System.out.println("Final Width: " + c2cms.getWidth());
        c2cms = new C2Cms(depth, (int) 1e2, (int) (1e3), 2, 4, width, SEED);
        StreamTest.test(c2cms, distFactor, totalCount, SEED, errorThresholdFactor, dist, true);
        System.out.println("Final Width: " + c2cms.getWidth());
    }
}
