package test.java.core;

import main.java.core.InputProcessor;
import main.java.counter.Counter;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class InputProcessorTest {

    static class FakeCounter implements Counter {
        int timesCalled = 0;
        int totalBytesReceived = 0;
        boolean finishCalled = false;

        @Override
        public void process(byte[] buffer, int bytesRead) {
            timesCalled++;
            totalBytesReceived += bytesRead;
        }
        
        @Override
        public void finish() {
            finishCalled = true;
        }

        @Override
        public long getCount() { return 0; }
    }

    @Test
    void shouldReadStreamAndPassToCounters() throws IOException {
        byte[] largeData = new byte[10000]; 
        InputStream in = new ByteArrayInputStream(largeData);
        
        FakeCounter fakeCounter = new FakeCounter();
        InputProcessor processor = new InputProcessor(List.of(fakeCounter));

        processor.process(in);

        assertEquals(2, fakeCounter.timesCalled, "Processor should have called the counter twice");
        assertEquals(10000, fakeCounter.totalBytesReceived, "Processor should have passed all 10,000 bytes");
    }

    @Test
    void shouldProcessFilePathsCorrectly(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("test.txt");
        Files.writeString(file, "hello");
        
        FakeCounter fakeCounter = new FakeCounter();
        InputProcessor processor = new InputProcessor(List.of(fakeCounter));

        processor.process(file);

        assertEquals(1, fakeCounter.timesCalled);
        assertEquals(5, fakeCounter.totalBytesReceived);
    }
}
