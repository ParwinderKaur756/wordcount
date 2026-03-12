package main.java.core;

import main.java.counter.Counter;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class InputProcessor {
    private final List<Counter> counters;

    public InputProcessor(List<Counter> counters) {
        this.counters = counters;
    }

    public void process(InputStream is) throws IOException {
        byte[] buffer = new byte[8192];
        int bytesRead;
        while((bytesRead = is.read(buffer)) != -1) {
            for(Counter counter:this.counters) {
                counter.process(buffer, bytesRead);
            }
        }
        for(Counter counter:this.counters) {
            counter.finish();
        }
    }

    public void process(Path file) throws IOException {
        try (InputStream is = Files.newInputStream(file)) {
            process(is);
        }
    }
}
