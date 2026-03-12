package main.java.app;

import main.java.core.InputProcessor;
import main.java.counter.Counter;
import main.java.counter.CounterFactory;
import main.java.io.InputParser;
import main.java.io.OutputFormatter;
import main.java.io.WcInput;
import main.java.io.WcOptions;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) throws IOException {
        List<WcOptions> wcOptionsSequence = List.of(WcOptions.LINE, WcOptions.WORD, WcOptions.BYTE, WcOptions.CHAR);
        Set<WcOptions> defaultWcOptions = Set.of(WcOptions.LINE, WcOptions.WORD, WcOptions.BYTE);
        InputParser inputParser = new InputParser(wcOptionsSequence, defaultWcOptions);
        WcInput wcInput = inputParser.parseArgs(args);
        List<Counter> counters = new ArrayList<>();
        for(WcOptions options:wcInput.getWcOptions()) {
            counters.add(CounterFactory.create(options));
        }
        InputProcessor inputProcessor = new InputProcessor(counters);
        if(wcInput.getFilePath() != null) {
            Path path = Path.of(wcInput.getFilePath());
            if (Files.isDirectory(path)) {
                System.err.println("wc: " + path + ": Is a directory");
            }
            inputProcessor.process(path);
        } else {
            inputProcessor.process(System.in);
        }

        OutputFormatter outputFormatter = new OutputFormatter(counters, wcInput.getFilePath());
        String output = outputFormatter.format();
        System.out.println(output);
    }
}
