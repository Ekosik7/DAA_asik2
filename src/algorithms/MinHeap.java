package algorithms;

import metrics.PerformanceTracker;
import java.util.ArrayList;
import java.util.List;

public class MinHeap {
    private List<Integer> a;
    private PerformanceTracker tracker;

    public MinHeap(PerformanceTracker tracker) {
        this.a = new ArrayList<>();
        this.tracker = tracker;
    }

    public void insert(int x) {
        a.add(x);
        tracker.access();
        siftUp(a.size() - 1);
    }

    public int extractMin() {
        if (a.isEmpty()) throw new RuntimeException("Heap is empty");
        int min = a.get(0);
        tracker.access();
        int last = a.remove(a.size() - 1);
        if (!a.isEmpty()) {
            a.set(0, last);
            siftDown(0);
        }
        return min;
    }

    private void siftUp(int i) {
        while (i > 0) {
            int p = (i - 1) / 2;
            tracker.compare();
            if (a.get(i) < a.get(p)) {
                swap(i, p);
                i = p;
            } else break;
        }
    }

    private void siftDown(int i) {
        int n = a.size();
        while (true) {
            int l = 2 * i + 1, r = 2 * i + 2, s = i;
            if (l < n) {
                tracker.compare();
                if (a.get(l) < a.get(s)) s = l;
            }
            if (r < n) {
                tracker.compare();
                if (a.get(r) < a.get(s)) s = r;
            }
            if (s != i) {
                swap(i, s);
                i = s;
            } else break;
        }
    }

    public void decreaseKey(int i, int newVal) {
        if (newVal > a.get(i)) throw new IllegalArgumentException("New key is larger");
        a.set(i, newVal);
        tracker.access();
        siftUp(i);
    }

    public void merge(MinHeap other) {
        for (int x : other.a) {
            insert(x);
        }
    }

    private void swap(int i, int j) {
        int t = a.get(i);
        a.set(i, a.get(j));
        a.set(j, t);
        tracker.swap();
    }
}
