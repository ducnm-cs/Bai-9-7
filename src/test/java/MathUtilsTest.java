import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MathUtilsTest {

    // Khởi tạo Logger của SLF4J
    private static final Logger logger = LoggerFactory.getLogger(MathUtilsTest.class);

    @BeforeAll
    public static void setUpAll() {
        logger.info("=== Bắt đầu chạy MathUtilsTest ===");
    }

    @AfterAll
    public static void tearDownAll() {
        logger.info("=== Kết thúc ===");
    }

    @Test
    public void testMax_aGreaterThanB() {
        assertEquals(10, MathUtils.max(10, 5));
    }

    @Test
    public void testMax_aEqualsB() {
        assertEquals(7, MathUtils.max(7, 7));
    }

    @Test
    public void testMax_aLessThanB() {
        assertEquals(20, MathUtils.max(5, 20));
    }

    @Test
    public void testMax_BoundaryValues() {
        assertEquals(Integer.MAX_VALUE, MathUtils.max(Integer.MAX_VALUE, 0));
        assertEquals(1, MathUtils.max(Integer.MIN_VALUE, 1));
        assertEquals(Integer.MAX_VALUE, MathUtils.max(Integer.MAX_VALUE, Integer.MIN_VALUE));
    }

    @Test
    public void testDivide_bGreaterThanZero() {
        assertEquals(2, MathUtils.divide(10, 5));
    }

    @Test
    public void testDivide_bLessThanZero() {
        assertEquals(-2, MathUtils.divide(10, -5));
    }

    @Test
    public void testDivide_bEqualsZero_ThrowsException() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> MathUtils.divide(10, 0)
        );
        assertEquals("Divider must not be zero", exception.getMessage());
    }
}