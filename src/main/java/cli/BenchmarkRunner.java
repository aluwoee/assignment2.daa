package cli;

import algorithms.HeapSort;
import metrics.PerformanceTracker;

import java.util.Arrays;
import java.util.Random;

public class BenchmarkRunner {
    public static void main(String[] args) {
        int n = 10000;  // размер массива
        int runs = 5;   // количество прогонов
        String type = "random"; // random | sorted | reversed

        Random rnd = new Random(42);
        long totalTime = 0;
        PerformanceTracker agg = new PerformanceTracker();

        for (int r = 0; r < runs; r++) {
            Integer[] arr = generateArray(n, type, rnd);
            PerformanceTracker tracker = new PerformanceTracker();

            long t0 = System.nanoTime();
            HeapSort.sort(arr, tracker);
            long t1 = System.nanoTime();

            totalTime += (t1 - t0);
            agg.addComparisons(tracker.getComparisons());
            agg.addSwaps(tracker.getSwaps());
            agg.addArrayAccesses(tracker.getArrayAccesses());
        }

        System.out.printf("HeapSort n=%d runs=%d avgTimeMs=%.3f %s%n",
                n, runs, (totalTime / 1e6) / runs, agg.toString());
    }

    private static Integer[] generateArray(int n, String type, Random rnd) {
        Integer[] a = new Integer[n];
        for (int i = 0; i < n; i++) a[i] = rnd.nextInt(1_000_000);

        if ("sorted".equalsIgnoreCase(type)) Arrays.sort(a);
        else if ("reversed".equalsIgnoreCase(type)) {
            Arrays.sort(a);
            for (int i = 0, j = n - 1; i < j; i++, j--) {
                int tmp = a[i]; a[i] = a[j]; a[j] = tmp;
            }
        }
        return a;
    }
}

