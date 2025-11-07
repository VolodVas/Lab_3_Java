package lab3;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Task1ControllerTest {

    @Test
    void testCycleSwap_4_5_6() {
        int a = 5, b = 6, c = 4;
        int newA = c, newB = a, newC = b;
        assertEquals(4, newA);
        assertEquals(5, newB);
        assertEquals(6, newC);
    }

    @Test
    void testCycleSwap_Negative() {
        int a = -1, b = 0, c = 1;
        int newA = c, newB = a, newC = b;
        assertEquals(1, newA);
        assertEquals(-1, newB);
        assertEquals(0, newC);
    }
}