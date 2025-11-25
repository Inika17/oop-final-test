import org.apache.commons.lang3.time.StopWatch;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;


import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.math.BigInteger;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class Q4Tester {
    private StopWatch mySW = new StopWatch();
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final ByteArrayOutputStream errContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    private final PrintStream originalErr = System.err;

    @Test
    @Order(1)
    void generateFibonacci() {
        mySW.start();
        List<BigInteger> listResults = Question4.generateFibonacci(50);
        mySW.stop();
        System.out.println("Execution time: " + mySW.getNanoTime());

        assertEquals("[1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, 2971215073, 4807526976, 7778742049, 12586269025]", listResults.toString());

        assertTrue(mySW.getTime() < 700000);
        mySW.reset();

    }

    @Test
    @Order(2)
    void printFibonacci() {
        System.setOut(new PrintStream(outContent));
        System.setErr(new PrintStream(errContent));
        Question4.printFibonacci(Question4.generateFibonacci(50));
        String outPut = outContent.toString();
        assertEquals("1" + System.lineSeparator() +
                "1" + System.lineSeparator() +
                "***" + System.lineSeparator() +
                "***" + System.lineSeparator() +
                "***" + System.lineSeparator() +
                "8" + System.lineSeparator() +
                "***" + System.lineSeparator() +
                "21" + System.lineSeparator() +
                "34" + System.lineSeparator() +
                "55" + System.lineSeparator() +
                "***" + System.lineSeparator() +
                "144" + System.lineSeparator() +
                "***" + System.lineSeparator() +
                "377" + System.lineSeparator() +
                "610" + System.lineSeparator() +
                "987" + System.lineSeparator() +
                "***" + System.lineSeparator() +
                "2584" + System.lineSeparator() +
                "4181" + System.lineSeparator() +
                "6765" + System.lineSeparator() +
                "10946" + System.lineSeparator() +
                "17711" + System.lineSeparator() +
                "***" + System.lineSeparator() +
                "46368" + System.lineSeparator() +
                "75025" + System.lineSeparator() +
                "121393" + System.lineSeparator() +
                "196418" + System.lineSeparator() +
                "317811" + System.lineSeparator() +
                "***" + System.lineSeparator() +
                "832040" + System.lineSeparator() +
                "1346269" + System.lineSeparator() +
                "2178309" + System.lineSeparator() +
                "3524578" + System.lineSeparator() +
                "5702887" + System.lineSeparator() +
                "9227465" + System.lineSeparator() +
                "14930352" + System.lineSeparator() +
                "24157817" + System.lineSeparator() +
                "39088169" + System.lineSeparator() +
                "63245986" + System.lineSeparator() +
                "102334155" + System.lineSeparator() +
                "165580141" + System.lineSeparator() +
                "267914296" + System.lineSeparator() +
                "***" + System.lineSeparator() +
                "701408733" + System.lineSeparator() +
                "1134903170" + System.lineSeparator() +
                "1836311903" + System.lineSeparator() +
                "***" + System.lineSeparator() +
                "4807526976" + System.lineSeparator() +
                "7778742049" + System.lineSeparator() +
                "12586269025" + System.lineSeparator(), outPut);
    }
}
