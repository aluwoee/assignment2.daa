package metrics;

public class PerformanceTracker {
    private long comparisons = 0;
    private long swaps = 0;
    private long arrayAccesses = 0;

    public void addComparison() { comparisons++; }
    public void addComparisons(long n) { comparisons += n; }

    public void addSwap() { swaps++; }
    public void addSwaps(long n) { swaps += n; }

    public void addArrayAccess() { arrayAccesses++; }
    public void addArrayAccesses(long n) { arrayAccesses += n; }

    public long getComparisons() { return comparisons; }
    public long getSwaps() { return swaps; }
    public long getArrayAccesses() { return arrayAccesses; }

    public void reset() {
        comparisons = swaps = arrayAccesses = 0;
    }

    @Override
    public String toString() {
        return String.format("comparisons=%d, swaps=%d, arrayAccesses=%d",
                comparisons, swaps, arrayAccesses);
    }
}


