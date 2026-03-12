package main.java.io;

import main.java.counter.Counter;

import java.util.List;

public class OutputFormatter {
    private final List<Counter> counters;
    private final String filePath;

    public OutputFormatter(List<Counter> counters, String filePath) {
        this.counters = counters;
        this.filePath = filePath;
    }

    public String format() {
        StringBuilder output = new StringBuilder();
        for (Counter counter:this.counters) {
            output.append(counter.getCount()).append(" ");
        }
        if(this.filePath != null) {
            output.append(this.filePath);
        }
        return output.toString().trim();
    }
}
