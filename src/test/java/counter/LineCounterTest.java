package test.java.counter;

import main.java.counter.LineCounter;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LineCounterTest {

    @Test
    void shouldCountLinesCorrectly() {
        LineCounter counter = new LineCounter();
        String data = "line 1\nline 2\nline 3\n";
        byte[] buffer = data.getBytes(StandardCharsets.UTF_8);
        
        counter.process(buffer, buffer.length);
        counter.finish();
        
        assertEquals(3, counter.getCount());
    }

    @Test
    void shouldAccumulateLinesOverMultipleChunks() {
        LineCounter counter = new LineCounter();
        byte[] chunk1 = "line 1\nli".getBytes(StandardCharsets.UTF_8);
        byte[] chunk2 = "ne 2\n".getBytes(StandardCharsets.UTF_8);
        
        counter.process(chunk1, chunk1.length);
        counter.process(chunk2, chunk2.length);
        counter.finish();
        
        assertEquals(2, counter.getCount());
    }

    @Test
    void shouldNotCountLineWithoutNewline() {
        LineCounter counter = new LineCounter();
        String data = "just one line without newline";
        byte[] buffer = data.getBytes(StandardCharsets.UTF_8);
        
        counter.process(buffer, buffer.length);
        counter.finish();
        
        assertEquals(0, counter.getCount());
    }
}
