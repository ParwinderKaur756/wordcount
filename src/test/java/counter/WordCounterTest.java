package test.java.counter;

import main.java.counter.WordCounter;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class WordCounterTest {

    @Test
    void shouldCountWordsCorrectly() {
        WordCounter counter = new WordCounter();
        String data = "hello world";
        byte[] buffer = data.getBytes(StandardCharsets.UTF_8);
        
        counter.process(buffer, buffer.length);
        counter.finish(); // Simulate EOF
        
        // "hello" and "world" = 2 words
        assertEquals(2, counter.getCount());
    }

    @Test
    void shouldHandleMultipleSpacesAndTabs() {
        WordCounter counter = new WordCounter();
        String data = "hello    world\t\tthis is\na\ntest";
        byte[] buffer = data.getBytes(StandardCharsets.UTF_8);
        
        counter.process(buffer, buffer.length);
        counter.finish();
        
        // "hello", "world", "this", "is", "a", "test" = 6 words
        assertEquals(6, counter.getCount());
    }

    @Test
    void shouldAccumulateWordsOverMultipleChunks() {
        WordCounter counter = new WordCounter();
        byte[] chunk1 = "hello wor".getBytes(StandardCharsets.UTF_8);
        byte[] chunk2 = "ld this is a test".getBytes(StandardCharsets.UTF_8);
        
        counter.process(chunk1, chunk1.length);
        counter.process(chunk2, chunk2.length);
        counter.finish();

        assertEquals(6, counter.getCount());
    }

    @Test
    void shouldHandleChunkEndingWithSpace() {
        WordCounter counter = new WordCounter();
        byte[] chunk1 = "hello ".getBytes(StandardCharsets.UTF_8);
        byte[] chunk2 = "world".getBytes(StandardCharsets.UTF_8);
        
        counter.process(chunk1, chunk1.length);
        counter.process(chunk2, chunk2.length);
        counter.finish();
        
        assertEquals(2, counter.getCount());
    }

    @Test
    void shouldHandleEmptyAndWhitespaceOnlyData() {
        WordCounter counter = new WordCounter();
        String data = "   \t \n  ";
        byte[] buffer = data.getBytes(StandardCharsets.UTF_8);
        
        counter.process(buffer, buffer.length);
        counter.finish();
        
        assertEquals(0, counter.getCount());
    }
}
