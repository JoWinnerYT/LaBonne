package chrominox.domains.games;

import chrominox.domains.ChroBag;
import chrominox.domains.generators.FakeChrominoGenerator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class ClassicChroGameTest {
    private ChroBag bag;
    private FakePlayers players;
    private ClassicChroGame classicGame;

    @BeforeEach
    public void setup() {
        bag = new ChroBag(FakeChrominoGenerator.DEFAULT.generateChrominoes());
        players = new FakePlayers();
        classicGame = new ClassicChroGame(bag, players);
    }

    @Test
    void should_not_end_game_when_all_players_passed_their_turn() {
        classicGame.pickChromino();
        classicGame.pass();

        classicGame.pickChromino();
        classicGame.pass();

        assertFalse(classicGame.isOver());
    }

    @Test
    void should_end_game_when_all_players_have_played_but_the_bag_is_empty() {
        bag = new ChroBag(FakeChrominoGenerator.TWENTY_ONE_SAMPLE);
        players = new FakePlayers();
        classicGame = new ClassicChroGame(bag, players);

        ChroGameMoves.playTA_4_2(classicGame);
        ChroGameMoves.playTA_4_4(classicGame);

        assertTrue(classicGame.isOver());
    }

}
