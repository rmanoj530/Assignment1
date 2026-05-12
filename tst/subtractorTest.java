import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class Subtractor {

    @Test
    public void testsubtract() {
        Subtractor a = new Subtractor();

        assertEquals(2, a.subtract(5, 3));
        assertEquals(0, a.subtract(1, 1));
        assertEquals(7, a.subtract(10, 3));
    }
}
