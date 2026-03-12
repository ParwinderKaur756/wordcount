package main.java.counter;


import main.java.io.WcOptions;

public class CounterFactory {
    public static Counter create(WcOptions option) {
        return switch (option) {
            case BYTE -> new ByteCounter();
            case LINE -> new LineCounter();
            case WORD -> new WordCounter();
            case CHAR -> new CharCounter();
        };
    }
}
