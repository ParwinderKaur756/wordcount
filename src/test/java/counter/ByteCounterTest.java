package test.java.counter;

import main.java.counter.ByteCounter;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ByteCounterTest {

    @Test
    void shouldCountBytesCorrectly() {
        ByteCounter counter = new ByteCounter();
        String data = "hello world";
        byte[] buffer = data.getBytes(StandardCharsets.UTF_8);
        
        counter.process(buffer, buffer.length);
        counter.finish();
        
        assertEquals(11, counter.getCount());
    }

    @Test
    void shouldAccumulateBytesOverMultipleChunks() {
        ByteCounter counter = new ByteCounter();
        byte[] chunk1 = "hello ".getBytes(StandardCharsets.UTF_8);
        byte[] chunk2 = "world".getBytes(StandardCharsets.UTF_8);
        
        counter.process(chunk1, chunk1.length);
        counter.process(chunk2, chunk2.length);
        counter.finish();
        
        assertEquals(11, counter.getCount());
    }
}
