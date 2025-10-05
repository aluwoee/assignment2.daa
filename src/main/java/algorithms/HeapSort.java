package algorithms;

import metrics.PerformanceTracker;
import java.util.Objects;

public class HeapSort {
    public static <T extends Comparable<? super T>> void sort(T[] arr, PerformanceTracker tracker) {
        Objects.requireNonNull(arr, "arr cannot be null");
        int n = arr.length;
        if (n < 2) return;

        for (int i = parent(n - 1); i >= 0; i--) {
            siftDown(arr, i, n, tracker);
        }

        for (int end = n - 1; end > 0; end--) {
            swap(arr, 0, end, tracker);
            siftDown(arr, 0, end, tracker);
        }
    }

    private static <T extends Comparable<? super T>> void siftDown(T[] arr, int root, int heapSize, PerformanceTracker tracker) {
        int child;
        while ((child = left(root)) < heapSize) {
            int swapIdx = root;
            if (tracker != null) {
                tracker.addArrayAccess();
                tracker.addArrayAccess();
                tracker.addComparison();
            }
            if (arr[swapIdx].compareTo(arr[child]) < 0) swapIdx = child;
            int right = child + 1;
            if (right < heapSize) {
                if (tracker != null) {
                    tracker.addArrayAccess();
                    tracker.addArrayAccess();
                    tracker.addComparison();
                }
                if (arr[swapIdx].compareTo(arr[right]) < 0) swapIdx = right;
            }
            if (swapIdx == root) return;
            swap(arr, root, swapIdx, tracker);
            root = swapIdx;
        }
    }

    private static int left(int i) { return 2 * i + 1; }
    private static int parent(int i) { return (i - 1) / 2; }

    private static <T> void swap(T[] arr, int i, int j, PerformanceTracker tracker) {
        if (tracker != null) tracker.addSwap();
        T tmp = arr[i];
        if (tracker != null) tracker.addArrayAccess();
        arr[i] = arr[j];
        if (tracker != null) tracker.addArrayAccess();
        arr[j] = tmp;
        if (tracker != null) tracker.addArrayAccess();
    }
}
