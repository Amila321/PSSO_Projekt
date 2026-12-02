import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;


class GoldenMasterTest {

    private static final long SEED = 42;

    @ParameterizedTest(name = "tryb {0}, poziom {1}")
    @CsvSource({"1,1", "1,2", "2,1", "2,2"})
    void partiaDajeIdentyczneWyjscie(String mode, String level) throws IOException {
        String input = mode + "\n"
                + level + "\n"
                + "Z9\n"
                + "K1\n"
                + "A1\n"
                + "A1\n"
                + allCoordinates(10);

        String output = runGame(input, SEED);

        Path golden = Path.of("src/test/resources/golden/game_" + mode + "_" + level + ".txt");
        if (!Files.exists(golden)) {
            Files.createDirectories(golden.getParent());
            Files.writeString(golden, output, StandardCharsets.UTF_8);
            fail("Zapisano nowy wzorzec " + golden + " – przejrzyj plik i uruchom test ponownie");
        }
        assertEquals(Files.readString(golden, StandardCharsets.UTF_8), output);
    }

    private String runGame(String input, long seed) {
        InputStream oldIn = System.in;
        PrintStream oldOut = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try {
            System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(buffer, true, StandardCharsets.UTF_8));
            Game.RANDOM = new Random(seed);
            new Game().start();
        } finally {
            System.setIn(oldIn);
            System.setOut(oldOut);
        }
        return buffer.toString(StandardCharsets.UTF_8);
    }

    private String allCoordinates(int size) {
        StringBuilder sb = new StringBuilder();
        for (int r = 1; r <= size; r++) {
            for (char c = 'A'; c < 'A' + size; c++) {
                sb.append(c).append(r).append('\n');
            }
        }
        return sb.toString();
    }
}