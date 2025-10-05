package cli;

import algorithms.HeapSort;
import metrics.PerformanceTracker;

public class Main {
    public static void main(String[] args) {
        Integer[] arr = {5, 3, 8, 1, 2};
        PerformanceTracker tracker = new PerformanceTracker();

        HeapSort.sort(arr, tracker);

        System.out.print("Sorted: ");
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println("\nMetrics: " + tracker);
    }
}
