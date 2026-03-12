package test.java.counter;

import main.java.counter.Counter;
import main.java.counter.CounterFactory;
import main.java.counter.ByteCounter;
import main.java.counter.LineCounter;
import main.java.counter.WordCounter;
import main.java.counter.CharCounter;
import main.java.io.WcOptions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;

public class CounterFactoryTest {

    @Test
    void shouldCreateByteCounter() {
        Counter counter = CounterFactory.create(WcOptions.BYTE);
        assertInstanceOf(ByteCounter.class, counter);
    }

    @Test
    void shouldCreateLineCounter() {
        Counter counter = CounterFactory.create(WcOptions.LINE);
        assertInstanceOf(LineCounter.class, counter);
    }

    @Test
    void shouldCreateWordCounter() {
        Counter counter = CounterFactory.create(WcOptions.WORD);
        assertInstanceOf(WordCounter.class, counter);
    }

    @Test
    void shouldCreateCharCounter() {
        Counter counter = CounterFactory.create(WcOptions.CHAR);
        assertInstanceOf(CharCounter.class, counter);
    }
}
