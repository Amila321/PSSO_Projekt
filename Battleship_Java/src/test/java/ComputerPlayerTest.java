import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ComputerPlayerTest {

    @BeforeEach
    void ustawZiarno() {
        Game.RANDOM = new Random(42);
    }

    @ParameterizedTest(name = "poziom {0}")
    @ValueSource(strings = {"EASY", "HARD"})
    void komputerNigdyNieStrzelaDwaRazyWToSamoPoleIZostajeNaPlanszy(String difficulty) {
        int size = 6;
        ComputerPlayer computer = new ComputerPlayer(difficulty, size);
        Set<String> shots = new HashSet<>();

        for (int i = 0; i < size * size; i++) {
            int[] shot = computer.nextShot();
            assertTrue(shot[0] >= 0 && shot[0] < size && shot[1] >= 0 && shot[1] < size);
            assertTrue(shots.add(shot[0] + "," + shot[1]), "powtórzony strzał w " + shot[0] + "," + shot[1]);
            computer.reportResult(shot[0], shot[1], i % 3 == 0 ? "HIT" : "MISS");
        }
        assertEquals(size * size, shots.size());
    }

    @Test
    void trybTrudnyPoTrafieniuStrzelaWSasiedniePole() {
        ComputerPlayer computer = new ComputerPlayer("HARD", 6);
        computer.reportResult(2, 2, "HIT");

        int[] shot = computer.nextShot();

        List<String> neighbours = List.of("1,2", "3,2", "2,1", "2,3");
        assertTrue(neighbours.contains(shot[0] + "," + shot[1]),
                "oczekiwano sąsiada pola (2,2), a był strzał w " + shot[0] + "," + shot[1]);
    }

    @Test
    void trybTrudnyOstrzeliwujeWszystkichCzterechSasiadow() {
        ComputerPlayer computer = new ComputerPlayer("HARD", 6);
        computer.reportResult(2, 2, "HIT");

        Set<String> shots = new HashSet<>();
        for (int i = 0; i < 4; i++) {
            int[] shot = computer.nextShot();
            shots.add(shot[0] + "," + shot[1]);
        }
        assertEquals(Set.of("1,2", "3,2", "2,1", "2,3"), shots);
    }

    @Test
    void trybTrudnyWRoguPlanszyNieWychodziPozaPlansze() {
        ComputerPlayer computer = new ComputerPlayer("HARD", 6);
        computer.reportResult(0, 0, "HIT");

        Set<String> shots = new HashSet<>();
        for (int i = 0; i < 2; i++) {
            int[] shot = computer.nextShot();
            shots.add(shot[0] + "," + shot[1]);
        }
        assertEquals(Set.of("1,0", "0,1"), shots);
    }

    @Test
    void trybLatwyIgnorujeTrafienia() {
        Game.RANDOM = new Random(7);
        ComputerPlayer withHit = new ComputerPlayer("EASY", 6);
        withHit.reportResult(2, 2, "HIT");
        int[] a = withHit.nextShot();

        Game.RANDOM = new Random(7);
        ComputerPlayer withoutHit = new ComputerPlayer("EASY", 6);
        int[] b = withoutHit.nextShot();

        assertEquals(b[0], a[0]);
        assertEquals(b[1], a[1]);
    }
}