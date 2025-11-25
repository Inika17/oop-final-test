import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class Tester_Q3b {
    Question3b Q3b = new Question3b();
    @Test
    void testAddWordsAndQuit1() {
        String input = "apple\nbanana\nZZZ\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);
        ArrayList<String> expected = new ArrayList<>(Arrays.asList("apple", "banana"));
        assertEquals(expected, Q3b.createList());
    }
    @Test
    void testAddWordsAndQuit2() {
        String input = "Monday\nTuesday\nWednesday\nZZZ\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);
        ArrayList<String> expected = new ArrayList<>(Arrays.asList("Monday", "Tuesday", "Wednesday"));
        assertEquals(expected, Q3b.createList());
    }

    @Test
    void testEmptyList() {
        String input = "ZZZ\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);
        ArrayList<String> expected = new ArrayList<>();
        assertEquals(expected, Q3b.createList());
    }

}
