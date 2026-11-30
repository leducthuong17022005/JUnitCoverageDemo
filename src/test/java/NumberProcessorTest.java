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
}