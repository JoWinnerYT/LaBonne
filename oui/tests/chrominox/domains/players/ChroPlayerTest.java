package chrominox.domains.players;

import static org.junit.jupiter.api.Assertions.*;

import chrominox.domains.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

class ChroPlayerTest {

	private static final String COLOR = "pink";
	public static final String NAME = "joueur 1";

	@Test
	void should_know_its_name_and_border_color() {
		var p1 = new ChroPlayer(NAME, COLOR);

		assertEquals(NAME, p1.getName());
		assertEquals(COLOR, p1.getPlayerColor());
	}

	@Test
	void should_have_an_empty_hand_and_no_chromino_selected_when_created() {
		var p1 = new ChroPlayer(NAME, COLOR);

		assertTrue(p1.isHandEmpty());
		assertFalse(p1.hasSelectedChromino());
	}

	@Test
	void should_have_a_score_of_0_when_created() {
		var p1 = new ChroPlayer(NAME, COLOR);

		assertEquals(0, p1.getScore());
	}

	@Test
	void should_accept_chrominoes_when_game_started() {
		var p1 = new ChroPlayer(NAME, COLOR);

		p1.onGameStarted(List.of(
				new Chromino(TileType.CYAN, TileType.CAMELEON, TileType.RED),
				new Chromino(TileType.MAGENTA, TileType.CAMELEON, TileType.RED),
				new Chromino(TileType.RED, TileType.RED, TileType.YELLOW),
				new Chromino(TileType.CYAN, TileType.CYAN, TileType.CYAN),
				new Chromino(TileType.MAGENTA, TileType.RED, TileType.YELLOW)
		));

		assertFalse(p1.isHandEmpty());
		assertFalse(p1.hasSelectedChromino());
	}

	@Test
	void should_iterate_on_his_hand() {
		var p1 = new ChroPlayer("bernard", COLOR);
		var givenChrominoes = List.of(
				new Chromino(TileType.CYAN, TileType.CAMELEON, TileType.RED),
				new Chromino(TileType.MAGENTA, TileType.CAMELEON, TileType.RED),
				new Chromino(TileType.RED, TileType.RED, TileType.YELLOW),
				new Chromino(TileType.CYAN, TileType.CYAN, TileType.CYAN),
				new Chromino(TileType.MAGENTA, TileType.RED, TileType.YELLOW)
		);

		p1.onGameStarted(givenChrominoes);

		assertIterableEquals(givenChrominoes, p1.getHand());
	}

	@Test
	void should_set_selected_coordinate_to_default_when_selection_confirmed() {
		var p1 = new ChroPlayer("bernard", COLOR);
		var givenChrominoes = List.of(
				new Chromino(TileType.CYAN, TileType.CAMELEON, TileType.RED),
				new Chromino(TileType.MAGENTA, TileType.CAMELEON, TileType.RED),
				new Chromino(TileType.RED, TileType.RED, TileType.YELLOW),
				new Chromino(TileType.CYAN, TileType.CYAN, TileType.CYAN),
				new Chromino(TileType.MAGENTA, TileType.RED, TileType.YELLOW)
		);
		p1.onGameStarted(givenChrominoes);

		p1.confirmSelection();

		assertTrue(p1.hasSelectedChromino());
		assertEquals(ChroPlayer.DEFAULT_COORDINATE, p1.getSelectedCoordinate());
	}

	@Test
	void should_have_no_chromino_selected_when_hand_is_empty() {
		var p1 = new ChroPlayer("bernard", COLOR);
		var givenChrominoes = List.<Chromino>of();
		p1.onGameStarted(givenChrominoes);

		p1.confirmSelection();

		assertFalse(p1.hasSelectedChromino());
		Assertions.assertEquals(Coordinate.UNKNOWN, p1.getSelectedCoordinate());
	}

	@Test
	void should_pick_the_first_chromino_when_selection_confirmed() {
		var p1 = new ChroPlayer("bernard", COLOR);
		var givenChrominoes = List.of(
				new Chromino(TileType.CYAN, TileType.CAMELEON, TileType.RED),
				new Chromino(TileType.MAGENTA, TileType.CAMELEON, TileType.RED),
				new Chromino(TileType.RED, TileType.RED, TileType.YELLOW),
				new Chromino(TileType.CYAN, TileType.CYAN, TileType.CYAN),
				new Chromino(TileType.MAGENTA, TileType.RED, TileType.YELLOW)
		);
		p1.onGameStarted(givenChrominoes);

		p1.confirmSelection();

		assertEquals(givenChrominoes.getFirst(), p1.getSelectedChromino());
	}

	@Test
	void should_raise_its_hand_size_by_one_when_he_accepts_a_new_chromino() {
		var p1 = new ChroPlayer(NAME, COLOR);
		var givenChrominoes = List.of(
				new Chromino(TileType.CYAN, TileType.CAMELEON, TileType.RED),
				new Chromino(TileType.MAGENTA, TileType.CAMELEON, TileType.RED),
				new Chromino(TileType.RED, TileType.RED, TileType.YELLOW),
				new Chromino(TileType.CYAN, TileType.CYAN, TileType.CYAN)

		);
		p1.onGameStarted(givenChrominoes);

		p1.accept(new Chromino(TileType.MAGENTA, TileType.RED, TileType.YELLOW));

		assertEquals(givenChrominoes.size() + 1, count(p1.getHand()));
	}

	@Test
	void should_select_the_last_accepted_chromino() {
		var p1 = new ChroPlayer(NAME, COLOR);
		var givenChrominoes = List.of(
				new Chromino(TileType.CYAN, TileType.CAMELEON, TileType.RED),
				new Chromino(TileType.MAGENTA, TileType.CAMELEON, TileType.RED),
				new Chromino(TileType.RED, TileType.RED, TileType.YELLOW),
				new Chromino(TileType.CYAN, TileType.CYAN, TileType.CYAN)

		);
		p1.onGameStarted(givenChrominoes);

		p1.accept(new Chromino(TileType.MAGENTA, TileType.RED, TileType.YELLOW));

		assertTrue(p1.hasSelectedChromino());
		assertEquals(ChroPlayer.DEFAULT_COORDINATE, p1.getSelectedCoordinate());
		assertEquals(new Chromino(TileType.MAGENTA, TileType.RED, TileType.YELLOW), p1.getSelectedChromino());
	}


	@Test
	void should_pass_to_next_active_chromino() {
		var p1 = new ChroPlayer(NAME, COLOR);
		var givenChrominoes = List.of(
				new Chromino(TileType.CYAN, TileType.CAMELEON, TileType.RED),
				new Chromino(TileType.MAGENTA, TileType.CAMELEON, TileType.RED),
				new Chromino(TileType.RED, TileType.RED, TileType.YELLOW),
				new Chromino(TileType.CYAN, TileType.CYAN, TileType.CYAN)

		);
		p1.onGameStarted(givenChrominoes);
		p1.selectNext();

		assertEquals(new Chromino(TileType.MAGENTA, TileType.CAMELEON, TileType.RED), p1.getSelectedChromino());
	}

	@Test
	void should_move_selection_coordinate() {
		var p1 = new ChroPlayer(NAME, COLOR);
		var givenChrominoes = List.of(
				new Chromino(TileType.CYAN, TileType.CAMELEON, TileType.RED),
				new Chromino(TileType.MAGENTA, TileType.CAMELEON, TileType.RED),
				new Chromino(TileType.RED, TileType.RED, TileType.YELLOW),
				new Chromino(TileType.CYAN, TileType.CYAN, TileType.CYAN)
		);
		p1.onGameStarted(givenChrominoes);
		p1.confirmSelection();

		p1.move(4, 1);

		var expected = new Coordinate(new Position2D(3, 1), new Position2D(4, 1), new Position2D(5, 1));
		assertEquals(expected, p1.getSelectedCoordinate());
	}

	@Test
	void should_rotate_selection_coordinate() {
		var p1 = new ChroPlayer(NAME, COLOR);
		var givenChrominoes = List.of(
				new Chromino(TileType.CYAN, TileType.CAMELEON, TileType.RED),
				new Chromino(TileType.MAGENTA, TileType.CAMELEON, TileType.RED),
				new Chromino(TileType.RED, TileType.RED, TileType.YELLOW),
				new Chromino(TileType.CYAN, TileType.CYAN, TileType.CYAN)

		);
		p1.onGameStarted(givenChrominoes);
		p1.confirmSelection();

		p1.rotate();

		var expected = new Coordinate(new Position2D(0, 1), new Position2D(0, 0), new Position2D(0, -1));
		assertEquals(expected, p1.getSelectedCoordinate());
	}

	@Test
	void should_not_move_nor_rotate_when_no_selection_was_confirmed() {
		var p1 = new ChroPlayer(NAME, COLOR);
		var givenChrominoes = List.of(
				new Chromino(TileType.CYAN, TileType.CAMELEON, TileType.RED),
				new Chromino(TileType.MAGENTA, TileType.CAMELEON, TileType.RED),
				new Chromino(TileType.RED, TileType.RED, TileType.YELLOW),
				new Chromino(TileType.CYAN, TileType.CYAN, TileType.CYAN)
		);
		p1.onGameStarted(givenChrominoes);

		p1.move(4, 1);
		p1.rotate();

		assertEquals(Coordinate.UNKNOWN, p1.getSelectedCoordinate());
	}

	@Test
	void should_reset_selection_coordinate() {
		var p1 = new ChroPlayer(NAME, COLOR);
		p1.accept(new Chromino(TileType.RED, TileType.RED, TileType.YELLOW));
		p1.confirmSelection();

		assertTrue(p1.hasSelectedChromino());

		p1.resetSelectionCoordinate();

		assertFalse(p1.hasSelectedChromino());
	}

	@Test
	void should_reduce_hand_by_one_and_reset_coordinate_when_score_updated() {
		var p1 = new ChroPlayer(NAME, COLOR);

		p1.onGameStarted(List.of(
				new Chromino(TileType.CYAN, TileType.CAMELEON, TileType.RED),
				new Chromino(TileType.MAGENTA, TileType.CAMELEON, TileType.RED),
				new Chromino(TileType.RED, TileType.RED, TileType.YELLOW),
				new Chromino(TileType.CYAN, TileType.CYAN, TileType.CYAN)
		));

		p1.updateScore(15);

		assertEquals(3, count(p1.getHand()));
		assertEquals(15, p1.getScore());
		assertEquals(Coordinate.UNKNOWN, p1.getSelectedCoordinate());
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

}
