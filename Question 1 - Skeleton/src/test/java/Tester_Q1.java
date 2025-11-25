import uob.oop.Question1;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

public class Tester_Q1 {

    // Variables for capturing and restoring standard output
    private final PrintStream originalOut = System.out;
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();


    @Test
    public void testOddEven(){
        Question1 myQ1 = new Question1();
        assertEquals(myQ1.oddEven(5),false);
        assertEquals(myQ1.oddEven(6),true);
    }

    @Test
    public void testSum(){
        Question1 myQ1 = new Question1();
        int[] myArray = {4, 5, 6, 7, 8};
        assertEquals(myQ1.sumNumbers(myArray),30);
    }

    @Test
    public void testFactors(){
        Question1 myQ1 = new Question1();
        assertEquals(myQ1.factors(10),2);
        assertEquals(myQ1.factors(9),1);
        assertEquals(myQ1.factors(19),0);
    }

    @Test
    public void testStars(){
        Question1 myQ1 = new Question1();
        System.setOut(new PrintStream(outContent));
        String expectedOutput = "*" + System.lineSeparator() + " **" +
                System.lineSeparator() + "***" + System.lineSeparator() + "****" +
                System.lineSeparator() + "*****";
        myQ1.triangleDraw(5);
        assertEquals(expectedOutput.trim(), outContent.toString().trim());
        outContent.reset();
        System.setOut(originalOut);
    }

    @Test
    public void testSwitch(){
        Question1 myQ1 = new Question1();
        assertEquals(myQ1.switchLang("Java"), 0);
        assertEquals(myQ1.switchLang("Python"), 1);
        assertEquals(myQ1.switchLang("C"), 2);
        assertEquals(myQ1.switchLang("C++"), 3);
    }

}
