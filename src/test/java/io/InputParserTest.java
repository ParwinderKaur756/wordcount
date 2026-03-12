package test.java.io;

import main.java.io.InputParser;
import main.java.io.WcInput;
import main.java.io.WcOptions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class InputParserTest {

    private InputParser inputParser;

    @BeforeEach
    void setUp() {
        List<WcOptions> sequence = List.of(WcOptions.LINE, WcOptions.WORD, WcOptions.BYTE);
        Set<WcOptions> defaults = Set.of(WcOptions.LINE, WcOptions.WORD, WcOptions.BYTE);
        inputParser = new InputParser(sequence, defaults);
    }

    @Test
    void shouldReturnDefaultOptionsWhenNoFlagsProvided() {
        String[] args = {"test.txt"};
        WcInput input = inputParser.parseArgs(args);
        
        assertEquals("test.txt", input.getFilePath());
        assertEquals(List.of(WcOptions.LINE, WcOptions.WORD, WcOptions.BYTE), input.getWcOptions());
    }

    @Test
    void shouldParseSingleFlagCorrectly() {
        String[] args = {"-c", "test.txt"};
        WcInput input = inputParser.parseArgs(args);
        
        assertEquals("test.txt", input.getFilePath());
        assertEquals(List.of(WcOptions.BYTE), input.getWcOptions());
    }

    @Test
    void shouldParseCombinedFlagsCorrectlyAndOrderThemBySequence() {
        String[] args = {"-cw", "test.txt"}; // Byte and Word
        WcInput input = inputParser.parseArgs(args);
        
        assertEquals("test.txt", input.getFilePath());
        // Sequence dictates WORD comes before BYTE
        assertEquals(List.of(WcOptions.WORD, WcOptions.BYTE), input.getWcOptions());
    }

    @Test
    void shouldHandleNoFileProvided() {
        String[] args = {"-l"};
        WcInput input = inputParser.parseArgs(args);
        
        assertNull(input.getFilePath());
        assertEquals(List.of(WcOptions.LINE), input.getWcOptions());
    }
}
