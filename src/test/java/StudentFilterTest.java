import org.junit.jupiter.api.*;
import java.io.*;
import java.nio.file.*;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class StudentFilterTest {

    private File inputFile;
    private File outputFile;

    @BeforeEach
    void setup() throws IOException {
        inputFile = File.createTempFile("input", ".txt");
        outputFile = File.createTempFile("output", ".txt");

        List<String> data = Arrays.asList(
                "Alice 5",
                "Bob 4",
                "Charlie 5",
                "David 3"
        );

        Files.write(inputFile.toPath(), data);
    }

    @Test
    void testFilter() throws IOException {
        StudentFilter.filterStudentsWithGrade5(inputFile, outputFile);

        List<String> result = Files.readAllLines(outputFile.toPath());

        assertEquals(Arrays.asList("Alice 5", "Charlie 5"), result);
    }
}
