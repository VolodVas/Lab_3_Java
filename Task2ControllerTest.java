package lab3;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Task2ControllerTest {

    private final String[] MONTHS = {"", "січень", "лютий", "березень", "квітень", "травень", "червень",
            "липень", "серпень", "вересень", "жовтень", "листопад", "грудень"};

    @Test
    void testMonthNames() {
        assertEquals("січень", MONTHS[1]);
        assertEquals("грудень", MONTHS[12]);
    }

    @Test
    void testInvalidMonth() {
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> {
            @SuppressWarnings("unused")
            String s = MONTHS[13];
        });
    }
}