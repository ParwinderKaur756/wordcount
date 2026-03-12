package test.java.counter;

import main.java.counter.CharCounter;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CharCounterTest {

    @Test
    void shouldCountAsciiCharactersCorrectly() {
        CharCounter counter = new CharCounter();
        String data = "hello world"; 
        byte[] buffer = data.getBytes(StandardCharsets.UTF_8);
        
        counter.process(buffer, buffer.length);
        counter.finish();
        
        assertEquals(11, counter.getCount());
    }

    @Test
    void shouldCountMultiByteUnicodeCharactersCorrectly() {
        CharCounter counter = new CharCounter();
        String data = "hello 世界😊";
        byte[] buffer = data.getBytes(StandardCharsets.UTF_8);
        
        counter.process(buffer, buffer.length);
        counter.finish();
        
        assertEquals(9, counter.getCount());
    }

    @Test
    void shouldHandleCharacterSplitAcrossChunks() {
        CharCounter counter = new CharCounter();
        // The emoji '😊' is 4 bytes: F0 9F 98 8A
        byte[] emojiBytes = "😊".getBytes(StandardCharsets.UTF_8);
        
        // Split the emoji exactly in half
        byte[] chunk1 = new byte[]{ emojiBytes[0], emojiBytes[1] };
        byte[] chunk2 = new byte[]{ emojiBytes[2], emojiBytes[3] };

        counter.process(chunk1, chunk1.length);
        counter.process(chunk2, chunk2.length);
        counter.finish();
        
        assertEquals(1, counter.getCount());
    }

    @Test
    void shouldHandleEmptyStream() {
        CharCounter counter = new CharCounter();
        byte[] buffer = new byte[0];
        
        counter.process(buffer, buffer.length);
        counter.finish();
        
        assertEquals(0, counter.getCount());
    }
}
