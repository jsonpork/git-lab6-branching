import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

class MainTest {
    @Test
    void printsMessagesFromBothBranchesWithoutArguments() {
        assertEquals(
            "Это добавлено в ветке main\nЭто добавлено в ветке dev",
            runMain()
        );
    }

    @Test
    void printsHelp() {
        assertEquals("Использование: java Main [--help|--version]", runMain("--help"));
    }

    @Test
    void printsVersion() {
        assertEquals(
            "Практическая работа №6, ветки main и dev объединены",
            runMain("--version")
        );
    }

    @Test
    void explainsUnknownArgument() {
        assertEquals(
            "Неизвестная команда: test\nИспользование: java Main [--help|--version]",
            runMain("test")
        );
    }

    private String runMain(String... args) {
        var output = new ByteArrayOutputStream();
        var originalOut = System.out;
        try (var capturedOut = new PrintStream(output, true, StandardCharsets.UTF_8)) {
            System.setOut(capturedOut);
            Main.main(args);
        } finally {
            System.setOut(originalOut);
        }
        return output.toString(StandardCharsets.UTF_8).replace("\r\n", "\n").strip();
    }
}
