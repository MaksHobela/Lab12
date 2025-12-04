package ucu.edu.ua.chain;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ATMTest {

    private final PrintStream standardOut = System.out;
    private final ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();

    @BeforeEach
    public void setUp() {
        System.setOut(new PrintStream(outputStreamCaptor));
    }

    @AfterEach
    public void tearDown() {
        System.setOut(standardOut);
    }

    private String normalizeOutput(String output) {
        return output.replaceAll("\\s+", " ").trim();
    }

    @Test
    public void testProcess60() {
        ATM bank = new ATM();
        bank.process(60);

        String expected = "You received 50 x 1 You received 10 x 1";
        
        assertEquals(expected, normalizeOutput(outputStreamCaptor.toString().replace("Started processing of60", "")));
    }

    @Test
    public void testProcess127() {
        ATM bank = new ATM();
        bank.process(127);

        String expected = "You received 50 x 2 You received 20 x 1 You received 1 x 7";
        
        assertEquals(expected, normalizeOutput(outputStreamCaptor.toString().replace("Started processing of127", "")));
    }

    @Test
    public void testProcess25() {
        ATM bank = new ATM();
        bank.process(25);

        String expected = "You received 20 x 1 You received 1 x 5";
        
        assertEquals(expected, normalizeOutput(outputStreamCaptor.toString().replace("Started processing of25", "")));
    }

    @Test
    public void testProcess1() {
        ATM bank = new ATM();
        bank.process(1);

        String expected = "You received 1 x 1";
        
        assertEquals(expected, normalizeOutput(outputStreamCaptor.toString().replace("Started processing of1", "")));
    }

    @Test
    public void testProcessZero() {
        ATM bank = new ATM();
        bank.process(0);

        String expected = "";
        
        assertEquals(expected, normalizeOutput(outputStreamCaptor.toString().replace("Started processing of0", "")));
    }
}