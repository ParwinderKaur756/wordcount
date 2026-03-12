package test.java.io;

import main.java.counter.ByteCounter;
import main.java.counter.Counter;
import main.java.counter.LineCounter;
import main.java.io.OutputFormatter;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OutputFormatterTest {

    @Test
    void shouldFormatMultipleCountersWithFilePath() {
        // Arrange
        LineCounter lineCounter = new LineCounter();
        lineCounter.process("\n\n\n".getBytes(), 3);
        lineCounter.finish();
        
        ByteCounter byteCounter = new ByteCounter();
        byteCounter.process(new byte[50], 50);
        byteCounter.finish();

        List<Counter> counters = List.of(lineCounter, byteCounter);
        OutputFormatter formatter = new OutputFormatter(counters, "test.txt");

        // Act
        String output = formatter.format();

        // Assert
        assertEquals("3 50 test.txt", output);
    }

    @Test
    void shouldFormatSingleCounterWithoutFilePath() {
        // Arrange
        ByteCounter byteCounter = new ByteCounter();
        byteCounter.process(new byte[42], 42);
        byteCounter.finish();

        List<Counter> counters = List.of(byteCounter);
        OutputFormatter formatter = new OutputFormatter(counters, null);

        // Act
        String output = formatter.format();

        // Assert
        assertEquals("42", output);
    }
}
