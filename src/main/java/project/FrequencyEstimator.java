package project;

public interface FrequencyEstimator {


    int getWidth();
    int getDepth();
    void addLong(long item);
    void addLong(long item, long count);
    long estimateCount(long item);
}
