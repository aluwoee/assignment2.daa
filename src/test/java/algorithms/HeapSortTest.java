package algorithms;

import metrics.PerformanceTracker;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HeapSortTest {
    @Test
    public void testHeapSortBasic() {
        Integer[] a = {3, 1, 4, 1, 5, 9, 2};
        HeapSort.sort(a, new PerformanceTracker());
        Integer[] expected = {1, 1, 2, 3, 4, 5, 9};
        assertArrayEquals(expected, a);
    }

    @Test
    public void testEmptySingle() {
        Integer[] a = new Integer[0];
        HeapSort.sort(a, new PerformanceTracker());
        assertEquals(0, a.length);

        Integer[] b = {42};
        HeapSort.sort(b, new PerformanceTracker());
        assertArrayEquals(new Integer[]{42}, b);
    }
}
