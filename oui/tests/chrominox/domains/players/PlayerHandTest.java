package chrominox.domains.players;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import chrominox.domains.Values;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class PlayerHandTest {

	/*
	 * Sources des tests paramétrés
	 */



	static List<Arguments> casualHands() {
		return List.of(
				Arguments.of(new PlayerHand(), new PlayerHand(List.of(Values.CHROMINO.get(0))),
						new PlayerHand(List.of(Values.CHROMINO.get(0), Values.CHROMINO.get(1)))),
				Arguments.of(new PlayerHand(List.of(Values.CHROMINO.get(0), Values.CHROMINO.get(1), Values.CHROMINO.get(2)))),
				Arguments.of(new PlayerHand(List.of(Values.CHROMINO.get(3), Values.CHROMINO.get(2), Values.CHROMINO.get(4)))),
				Arguments.of(new PlayerHand(List.of(Values.CHROMINO.get(0), Values.CHROMINO.get(1), Values.CHROMINO.get(2),
						Values.CHROMINO.get(3), Values.CHROMINO.get(4), Values.CHROMINO.get(5),
						Values.CHROMINO.get(6)))));
	}

	/*
	 * Test des constructeurs
	 */

	@Test
	void should_init_with_empty_and_mutable_list_when_create() {
		var hand = new PlayerHand();

		assertEquals(0, hand.size());
	}

	@Test
	void should_iterate_on_initial_chrominoes() {
		var chrominoes = List.of(Values.CHROMINO.get(0), Values.CHROMINO.get(1), Values.CHROMINO.get(2));
		var hand = new PlayerHand(chrominoes);

		assertEquals(3, hand.size());
		assertIterableEquals(chrominoes, hand);
	}


	@ParameterizedTest
	@MethodSource("fullHands")
	void should_move_to_next_chromino(PlayerHand hand) {
		var currentChromino = hand.getSelected();
		hand.selectNext();

		var nextChromino = hand.getSelected();

		assertNotEquals(currentChromino, nextChromino);
		assertEquals(hand.get(0), currentChromino);
		assertEquals(hand.get(1), nextChromino);
	}

	static List<Arguments> fullHands() {
		return List.of(Arguments.of(new PlayerHand(List.of(Values.CHROMINO.get(0), Values.CHROMINO.get(1)))),
				Arguments.of(new PlayerHand(List.of(Values.CHROMINO.get(0), Values.CHROMINO.get(1), Values.CHROMINO.get(2)))),
				Arguments.of(new PlayerHand(List.of(Values.CHROMINO.get(3), Values.CHROMINO.get(2), Values.CHROMINO.get(4)))),
				Arguments.of(new PlayerHand(List.of(Values.CHROMINO.get(0), Values.CHROMINO.get(1), Values.CHROMINO.get(2),
						Values.CHROMINO.get(3), Values.CHROMINO.get(4), Values.CHROMINO.get(5),
						Values.CHROMINO.get(6)))));
	}

	@Test
	void should_throw_exeption_when_getActive_on_empty_hands() {
		var hand = new PlayerHand();

		assertThrows(IndexOutOfBoundsException.class, () -> hand.getSelected());
	}

	@ParameterizedTest
	@MethodSource("iterations")
	void should_give_same_chromino_when_next_is_called_on_a_singleton_hand(int selectNextCallsCount) {
		var hand = new PlayerHand(List.of(Values.CHROMINO.get(0)));
		var current = hand.getSelected();

		for (int i = 0; i < selectNextCallsCount; i++) {
			hand.selectNext();
		}

		assertEquals(hand.getSelected(), current);
	}

	static List<Arguments> iterations() {
		return List.of(
				Arguments.of(1),
				Arguments.of(5),
				Arguments.of(10),
				Arguments.of(11),
				Arguments.of(16),
				Arguments.of(49));
	}

	@ParameterizedTest
	@MethodSource("fullHands")
	void should_throw_exception_when_get_is_called_with_out_of_bounds_args(PlayerHand hand) {
		assertThrows(IndexOutOfBoundsException.class, () -> hand.get(-1));
		assertThrows(IndexOutOfBoundsException.class, () -> hand.get(hand.size()));
	}

	@Test
	void should_get_correct_position_when_get() {
		var hand = new PlayerHand(List.of(Values.CHROMINO.get(0), Values.CHROMINO.get(1), Values.CHROMINO.get(2)));

		assertEquals(Values.CHROMINO.get(1), hand.get(1));
		assertEquals(Values.CHROMINO.get(2), hand.get(hand.size() - 1));
	}

	/*
	 * Test de add(Chromino) et add(Collection)
	 */

	@ParameterizedTest
	@MethodSource("casualHands")
	void should_increase_size_of_hands_by_1_when_add_chromino(PlayerHand hand) {
		int before = hand.size();

		hand.add(Values.CHROMINO.get(5));

		assertEquals(before + 1, hand.size());
	}

	@ParameterizedTest
	@MethodSource("fullHands")
	void should_reduce_hands_and_set_active_to_0(PlayerHand hand) {
		int prevSize = hand.size();
		
		hand.selectNext();
		hand.selectNext();

		hand.removeSelected();

		assertEquals(prevSize - 1, hand.size());
		assertEquals(hand.getSelected(), hand.get(0));
	}

	@Test
	void should_ignore_removal_when_hand_is_empty() {
		var hand = new PlayerHand();

		hand.removeSelected();

		assertEquals(0, hand.size());
	}
}
