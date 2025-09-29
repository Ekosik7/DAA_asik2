package metrics;

public class PerformanceTracker {
    private long comparisons;
    private long swaps;
    private long accesses;

    public void compare() { comparisons++; }
    public void swap() { swaps++; }
    public void access() { accesses++; }

    public void reset() {
        comparisons = swaps = accesses = 0;
    }

    public String report() {
        return "Comparisons: " + comparisons +
                ", Swaps: " + swaps +
                ", Accesses: " + accesses;
    }
}
