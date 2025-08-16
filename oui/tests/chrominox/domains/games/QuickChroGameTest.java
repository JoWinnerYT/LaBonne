package chrominox.domains.games;

import chrominox.domains.*;
import chrominox.domains.generators.FakeChrominoGenerator;
import com.tngtech.archunit.thirdparty.com.google.common.collect.Iterables;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Valide la classe QuickChroGameTest
 * 
 * @see {@link QuickChroGame}
 * */
class QuickChroGameTest {

    private ChroBag bag;
    private FakePlayers players;
    private QuickChroGame quickGame;

    @BeforeEach
    void setup() {
        bag = new ChroBag(FakeChrominoGenerator.DEFAULT.generateChrominoes());
        players = new FakePlayers();
        quickGame = new QuickChroGame(bag, players);
    }

    @Test
    void should_give_chrominoes_to_players_and_pick_a_first_player() {
        for(var player : quickGame.getPlayers()) {
            assertEquals(5, count(player.getHand()));
        }

        assertEquals(80 - 10 - 1, bag.size());
        assertEquals("p1", quickGame.getActivePlayer().getName());
    }

    private int count(Iterable<Chromino> hand) {
		var counter = 0;
		for(var c : hand) {
			if(c != null) {
				++counter;
			}
		}
		return counter;
	}

	@Test
    void should_add_a_cameleon_chromino_at_the_center_of_the_mosaic_after_creation() {
        var positions = new ArrayList<Position2D>();
        Iterables.addAll(positions, quickGame.eachPosition());

        assertEquals(3, positions.size());
        assertEquals(TileType.CYAN, quickGame.getTileAt(new Position2D(-1, 0)));
        assertEquals(TileType.CAMELEON, quickGame.getTileAt(new Position2D(0, 0)));
        assertEquals(TileType.RED, quickGame.getTileAt(new Position2D(1, 0)));
    }

    @Test
    void should_make_the_other_player_active_when_chromino_set() {
        var firstPlayer = quickGame.getActivePlayer();

        quickGame.confirmSelection();
        quickGame.move(1, -1);
        quickGame.addSelectionToMosaic();

        var otherPlayer = quickGame.getActivePlayer();
        assertNotSame(firstPlayer, otherPlayer);
    }

    @Test
    void should_reject_pass_when_no_chromino_was_picked() {
        var firstPlayer = quickGame.getActivePlayer();

        quickGame.pass();

        var nextPlayer = quickGame.getActivePlayer();
        assertFalse(quickGame.hasPickedChromino());
        assertSame(firstPlayer, nextPlayer);
    }

    @Test
    void should_accept_pass_when_chromino_was_picked() {
        var firstPlayer = quickGame.getActivePlayer();

        quickGame.pickChromino();
        quickGame.pass();

        var nextPlayer = quickGame.getActivePlayer();
        assertNotSame(firstPlayer, nextPlayer);
    }

    @Test
    void should_reject_a_second_pick_on_the_same_round() {
        quickGame.pickChromino();
        assertFalse(quickGame.pickChromino());
    }

    @Test
    void should_end_game_when_all_players_passed_their_turn() {
        quickGame.pickChromino();
        quickGame.pass();

        quickGame.pickChromino();
        quickGame.pass();

        assertTrue(quickGame.isOver());
    }

    @Test
    void should_reject_setting_chromino_when_not_enough_contact() {
        var actual = ChroGameMoves.playTA_4_1(quickGame);

        assertEquals(ActionResult.AT_LEAST_TWO, actual);
        assertEquals(0, quickGame.getActivePlayer().getScore());
    }

    @Test
    void should_accept_setting_chromino() {
        var actual = ChroGameMoves.playTA_4_2(quickGame);

        assertFalse(quickGame.isOver());
        assertEquals(ActionResult.SUCCESS, actual);
        assertEquals(7, players.getScoreOf("p1"));
    }

    @Test
    void should_accept_all_players_to_add_chromino() {
        ChroGameMoves.playTA_4_2(quickGame);
        var actual = ChroGameMoves.playTA_4_4(quickGame);

        assertFalse(quickGame.isOver());
        assertEquals(ActionResult.SUCCESS, actual);
        assertEquals(7, players.getScoreOf("p1"));
        assertEquals(8, players.getScoreOf("p2"));
    }

    @Test
    void should_update_the_mosaic_depending_on_players_action() {
        ChroGameMoves.playTA_4_2(quickGame);
        ChroGameMoves.playTA_4_4(quickGame);
        ChroGameMoves.playTA_4_5(quickGame);
        ChroGameMoves.playTA_4_6(quickGame);
        ChroGameMoves.playTA_5_3(quickGame);

        var count = 0;
        for(var pos : quickGame.eachPosition()) {
        	assertNotNull(pos);
            ++count;
        }

        assertEquals(18, count);
    }

    @Test
    void should_not_end_game_before_every_one_has_played() {
        ChroGameMoves.playTA_4_2(quickGame);
        ChroGameMoves.playTA_4_4(quickGame);
        ChroGameMoves.playTA_4_5(quickGame);
        ChroGameMoves.playTA_4_6(quickGame);
        ChroGameMoves.playTA_5_3(quickGame);
        ChroGameMoves.playTA_5_4(quickGame);
        ChroGameMoves.playTA_7_before(quickGame);

        assertFalse(quickGame.isOver());
        assertEquals("p2", quickGame.getActivePlayer().getName());
    }

    @Test
    void should_end_game_after_player_two_has_passed() {
        ChroGameMoves.playTA_4_2(quickGame);
        ChroGameMoves.playTA_4_4(quickGame);
        ChroGameMoves.playTA_4_5(quickGame);
        ChroGameMoves.playTA_4_6(quickGame);
        ChroGameMoves.playTA_5_3(quickGame);
        ChroGameMoves.playTA_5_4(quickGame);
        ChroGameMoves.playTA_7_before(quickGame);
        ChroGameMoves.playTA_7_2(quickGame);


        assertTrue(quickGame.isOver());
    }


    @Test
    void should_end_game_after_player_two_has_set_a_chromino() {
        ChroGameMoves.playTA_4_2(quickGame);
        ChroGameMoves.playTA_4_4(quickGame);
        ChroGameMoves.playTA_4_5(quickGame);
        ChroGameMoves.playTA_4_6(quickGame);
        ChroGameMoves.playTA_5_3(quickGame);
        ChroGameMoves.playTA_5_4(quickGame);
        ChroGameMoves.playTA_7_before(quickGame);
        ChroGameMoves.playTA_7_3(quickGame);

        assertTrue(quickGame.isOver());
    }

    @Test
    void should_end_game_when_the_bag_is_empty() {
        bag = new ChroBag(FakeChrominoGenerator.ELEVEN_SAMPLE);
        quickGame = new QuickChroGame(bag, players);

        ChroGameMoves.playTA_4_2(quickGame);

        assertTrue(quickGame.isOver());
    }


    @Test
    void should_update_score_by_removing_the_chrominoes_still_in_hand() {
        ChroGameMoves.playTA_4_2(quickGame);
        ChroGameMoves.playTA_4_4(quickGame);
        ChroGameMoves.playTA_4_5(quickGame);
        ChroGameMoves.playTA_4_6(quickGame);
        ChroGameMoves.playTA_5_3(quickGame);
        ChroGameMoves.playTA_5_4(quickGame);
        ChroGameMoves.playTA_7_before(quickGame);
        ChroGameMoves.playTA_7_2(quickGame);

        quickGame.removeRemainingPoints();

        assertEquals(43, players.getScoreOf("p1"));
        assertEquals(23, players.getScoreOf("p2"));
    }

    @Test
    void should_update_score_by_removing_the_chrominoes_still_in_hand_sample_2() {
        ChroGameMoves.playTA_4_2(quickGame);
        ChroGameMoves.playTA_4_4(quickGame);
        ChroGameMoves.playTA_4_5(quickGame);
        ChroGameMoves.playTA_4_6(quickGame);
        ChroGameMoves.playTA_5_3(quickGame);
        ChroGameMoves.playTA_5_4(quickGame);
        ChroGameMoves.playTA_7_before(quickGame);
        ChroGameMoves.playTA_7_3(quickGame);

        quickGame.removeRemainingPoints();

        assertEquals(43, players.getScoreOf("p1"));
        assertEquals(35, players.getScoreOf("p2"));
    }

}
