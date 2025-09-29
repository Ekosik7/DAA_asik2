package cli;

import algorithms.MinHeap;
import algorithms.MaxHeap;
import metrics.PerformanceTracker;
import java.util.Random;

public class BenchmarkRunner {
    public static void main(String[] args) {
        int n = args.length > 0 ? Integer.parseInt(args[0]) : 1000;
        Random rnd = new Random();
        PerformanceTracker tracker = new PerformanceTracker();

        MinHeap minHeap = new MinHeap(tracker);
        for (int i = 0; i < n; i++) {
            minHeap.insert(rnd.nextInt(100000));
        }
        System.out.println("MinHeap built. " + tracker.report());

        tracker.reset();
        MaxHeap maxHeap = new MaxHeap(tracker);
        for (int i = 0; i < n; i++) {
            maxHeap.insert(rnd.nextInt(100000));
        }
        System.out.println("MaxHeap built. " + tracker.report());
    }
}
