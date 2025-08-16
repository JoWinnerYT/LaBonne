package chrominox.domains.players;

import chrominox.domains.Player;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Valide la classe ChroPlayersRound
 * 
 * @see {@link ChroPlayersRound}
 * */
class ChroPlayersRoundTest {
    private static final String PLAYER_2_COLOR = "orange";
	private static final String PLAYER_1_COLOR = "pink";
	private static final String PLAYER_2_NAME = "joueur 2";
	private static final String PLAYER_1_NAME = "joueur 1";

	@Test
    void should_pick_a_player_randomly() {
        var p1 = new ChroPlayer(PLAYER_1_NAME,PLAYER_1_COLOR);
        var p2 = new ChroPlayer(PLAYER_2_NAME,PLAYER_2_COLOR);
        int[] counts = {0,0};

        for(int i=0; i < 1000; ++i) {
            var round = new ChroPlayersRound(List.of(p1, p2));
            if(round.getActivePlayer().equals(p1)) {
                counts[0]++;
            } else if(round.getActivePlayer().equals(p2)) {
                counts[1]++;
            }
        }

        assertTrue(counts[0] > 10);
        assertTrue(counts[1] > 10);
        assertEquals(1000, counts[0] + counts[1]);
    }

    @Test
    void should_iterate_on_players() {
        var p1 = new ChroPlayer(PLAYER_1_NAME,PLAYER_1_COLOR);
        var p2 = new ChroPlayer(PLAYER_2_NAME,PLAYER_2_COLOR);
        List<Player> players = List.of(p1, p2);

        var round = new ChroPlayersRound(players);

        assertIterableEquals(players, round);
    }

    @Test
    void should_tell_that_no_one_has_played_or_passed_when_created() {
        var p1 = new ChroPlayer(PLAYER_1_NAME,PLAYER_1_COLOR);
        var p2 = new ChroPlayer(PLAYER_2_NAME,PLAYER_2_COLOR);
        List<Player> players = List.of(p1, p2);

        var round = new ChroPlayersRound(players);

        assertFalse(round.hasAllPlayed());
        assertFalse(round.hasAllPlayed());
    }

    @Test
    void should_move_to_the_next_player_on_pass() {
        var p1 = new ChroPlayer(PLAYER_1_NAME,PLAYER_1_COLOR);
        var p2 = new ChroPlayer(PLAYER_2_NAME,PLAYER_2_COLOR);
        List<Player> players = List.of(p1, p2);
        var round = new ChroPlayersRound(players);
        var oldActivePlayer = round.getActivePlayer();

        round.onPass();
        var newActivePlayer = round.getActivePlayer();
        assertNotEquals(oldActivePlayer, newActivePlayer);
    }

    @Test
    void should_move_to_the_next_player_on_chromino_added() {
        var p1 = new ChroPlayer(PLAYER_1_NAME,PLAYER_1_COLOR);
        var p2 = new ChroPlayer(PLAYER_2_NAME,PLAYER_2_COLOR);
        List<Player> players = List.of(p1, p2);
        var round = new ChroPlayersRound(players);

        round.onPass();
        round.onPass();

        assertTrue(round.hasAllPlayed());
        assertTrue(round.hasAllPassed());
    }

    @Test
    void should_go_back_to_the_first_player_after_completing_on_round() {
        var p1 = new ChroPlayer(PLAYER_1_NAME,PLAYER_1_COLOR);
        var p2 = new ChroPlayer(PLAYER_2_NAME,PLAYER_2_COLOR);
        List<Player> players = List.of(p1, p2);
        var round = new ChroPlayersRound(players);
        var firstActivePlayer = round.getActivePlayer();

        round.onPass();
        round.onChrominoAdded();

        var newActivePlayer = round.getActivePlayer();
        assertEquals(firstActivePlayer, newActivePlayer);
    }

    @Test
    void should_tell_when_all_players_have_played_and_passed() {
        var p1 = new ChroPlayer(PLAYER_1_NAME,PLAYER_1_COLOR);
        var p2 = new ChroPlayer(PLAYER_2_NAME,PLAYER_2_COLOR);
        List<Player> players = List.of(p1, p2);
        var round = new ChroPlayersRound(players);
        var firstActivePlayer = round.getActivePlayer();

        round.onPass();
        round.onChrominoAdded();

        var newActivePlayer = round.getActivePlayer();
        assertEquals(firstActivePlayer, newActivePlayer);
    }

    @Test
    void should_clear_round_when_all_player_has_played() {
        var p1 = new ChroPlayer(PLAYER_1_NAME,PLAYER_1_COLOR);
        var p2 = new ChroPlayer(PLAYER_2_NAME,PLAYER_2_COLOR);
        List<Player> players = List.of(p1, p2);
        var round = new ChroPlayersRound(players);

        round.onPass();
        round.onChrominoAdded();

        round.tryToClearRound();
        assertFalse(round.hasAllPlayed());
        assertFalse(round.hasAllPassed());
    }

    @Test
    void should_ignore_round_cleaning_when_some_player_has_not_played_yet() {
        var p1 = new ChroPlayer(PLAYER_1_NAME,PLAYER_1_COLOR);
        var p2 = new ChroPlayer(PLAYER_2_NAME,PLAYER_2_COLOR);
        List<Player> players = List.of(p1, p2);
        var round = new ChroPlayersRound(players);

        round.onPass();
        round.tryToClearRound();

        assertFalse(round.hasAllPlayed());
        assertFalse(round.hasAllPassed());
    }
}
