import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Tester_Q3a {

    @Test
    void testMonday() {
        String input = "1\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);
        assertEquals("Monday!", Question3a.getWeekday());
    }

    @Test
    void testTuesday() {
        String input = "2\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);
        assertEquals("Tuesday!", Question3a.getWeekday());
    }

    @Test
    void testWednesday() {
        String input = "3\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);
        assertEquals("Wednesday!", Question3a.getWeekday());
    }

    @Test
    void testThursday() {
        String input = "4\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);
        assertEquals("Thursday!", Question3a.getWeekday());
    }

    @Test
    void testFriday() {
        String input = "5\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);
        assertEquals("Friday!", Question3a.getWeekday());
    }

    @Test
    void testSaturday() {
        String input = "6\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);
        assertEquals("Saturday!", Question3a.getWeekday());
    }

    @Test
    void testSunday() {
        String input = "7\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);
        assertEquals("Sunday!", Question3a.getWeekday());
    }

    @Test
    void testInvalid() {
        String input = "8\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);
        assertEquals("Invalid", Question3a.getWeekday());
    }
}
