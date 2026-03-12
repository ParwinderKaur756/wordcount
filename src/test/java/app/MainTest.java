package test.java.app;

import main.java.app.Main;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    private final PrintStream standardOut = System.out;
    private final InputStream standardIn = System.in;
    private final ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();

    @BeforeEach
    public void setUp() {
        System.setOut(new PrintStream(outputStreamCaptor));
    }

    @AfterEach
    public void tearDown() {
        System.setOut(standardOut);
        System.setIn(standardIn);
    }

    @Test
    void shouldPrintByteCountForFile(@TempDir Path tempDir) throws Exception {
        Path file = tempDir.resolve("test.txt");
        Files.writeString(file, "hello");
        String[] args = {"-c", file.toAbsolutePath().toString()};
        Main.main(args);
        String expectedOutput = "5 " + file.toAbsolutePath().toString();
        assertEquals(expectedOutput, outputStreamCaptor.toString().trim());
    }

    @Test
    void shouldPrintByteCountForStdin() throws Exception {
        String inputData = "hello world";
        ByteArrayInputStream in = new ByteArrayInputStream(inputData.getBytes(StandardCharsets.UTF_8));
        System.setIn(in);
        String[] args = {"-c"};
        Main.main(args);
        String expectedOutput = "11";
        assertEquals(expectedOutput, outputStreamCaptor.toString().trim());
    }

    @Test
    void shouldPrintLineCountForFile(@TempDir Path tempDir) throws Exception {
        Path file = tempDir.resolve("lines.txt");
        Files.writeString(file, "line 1\nline 2\nline 3\n");
        String[] args = {"-l", file.toAbsolutePath().toString()};
        Main.main(args);
        String expectedOutput = "3 " + file.toAbsolutePath().toString();
        assertEquals(expectedOutput, outputStreamCaptor.toString().trim());
    }

    @Test
    void shouldPrintLineCountForStdin() throws Exception {
        String inputData = "line 1\nline 2\nline 3\n";
        ByteArrayInputStream in = new ByteArrayInputStream(inputData.getBytes(StandardCharsets.UTF_8));
        System.setIn(in);
        String[] args = {"-l"};
        Main.main(args);
        String expectedOutput = "3";
        assertEquals(expectedOutput, outputStreamCaptor.toString().trim());
    }

    @Test
    void shouldHandleMultipleFlagsInAnyOrder(@TempDir Path tempDir) throws Exception {
        Path file = tempDir.resolve("multi.txt");
        Files.writeString(file, "hello\nworld\n");
        String[] args = {"-c", "-l", file.toAbsolutePath().toString()};
        Main.main(args);
        
        String expectedOutput = "2 12 " + file.toAbsolutePath().toString();
        assertEquals(expectedOutput, outputStreamCaptor.toString().trim());
    }

    @Test
    void shouldPrintCharCountForFile(@TempDir Path tempDir) throws Exception {
        Path file = tempDir.resolve("chars.txt");
        // "hello" = 5, " " = 1, "世" = 3 bytes (1 char), "界" = 3 bytes (1 char), "😊" = 4 bytes (1 char)
        // Total characters = 5 + 1 + 1 + 1 + 1 = 9
        Files.write(file, "hello 世界😊".getBytes(StandardCharsets.UTF_8));
        String[] args = {"-m", file.toAbsolutePath().toString()};
        Main.main(args);
        String expectedOutput = "9 " + file.toAbsolutePath().toString();
        assertEquals(expectedOutput, outputStreamCaptor.toString().trim());
    }

    @Test
    void shouldHandleCombinedFlags(@TempDir Path tempDir) throws Exception {
        Path file = tempDir.resolve("combined.txt");
        Files.writeString(file, "hello\nworld\n");
        String[] args = {"-cl", file.toAbsolutePath().toString()};
        Main.main(args);
        
        String expectedOutput = "2 12 " + file.toAbsolutePath().toString();
        assertEquals(expectedOutput, outputStreamCaptor.toString().trim());
    }
}
