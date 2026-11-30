import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class NumberProcessorTest {

    private final NumberProcessor processor = new NumberProcessor();

    // --- Issue #1: Bao phủ tất cả các lệnh (Statement Coverage) ---

    @Test
    void testNullArray() {
        assertEquals(0, processor.sumPositiveEven(null));
    }

    @Test
    void testSinglePositiveEvenNumber() {
        assertEquals(4, processor.sumPositiveEven(new int[]{4}));
    }

    // --- Issue #2: Bao phủ tất cả các đường đi (Path Coverage) ---

    @Test
    void testEmptyArray_SkipLoop() {
        assertEquals(0, processor.sumPositiveEven(new int[]{}));
    }

    @Test
    void testOddAndNegativeNumbers_IfFalseBranch() {
        assertEquals(0, processor.sumPositiveEven(new int[]{-2, 0, 3}));
    }

    @Test
    void testMixedNumbers_MultipleIterations() {
        assertEquals(10, processor.sumPositiveEven(new int[]{-4, 0, 1, 2, 5, 8}));
    }
}