package chrominox.domains;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class Position2DTest {
	@Test
	void should_make_a_new_position_when_move() {
		var origin = new Position2D(0, 0);

		var actual = origin.move(1, 1);

		assertEquals(1, actual.getX());
		assertEquals(1, actual.getY());
	}

	@ParameterizedTest
	@MethodSource("nextToCenter")
	void should_be_next_to(Position2D p2) {
		var p1 = new Position2D(0, 0);

		assertTrue(p1.isNextTo(p2));
		assertTrue(p2.isNextTo(p1));
	}

	static List<Arguments> nextToCenter() {
		return List.of(Arguments.of(new Position2D(1, 0)),
				Arguments.of(new Position2D(0, 1)),
				Arguments.of(new Position2D(-1, 0)),
				Arguments.of(new Position2D(0, -1)));
	}

	@Test
	void should_not_be_nextTo_when_equals() {
		var p1 = new Position2D(3, 3);
		var p2 = new Position2D(3, 3);
		
		assertFalse(p1.isNextTo(p2));
		assertFalse(p2.isNextTo(p1));
	}
	
	@Test
	void should_turn_around_0_0_when_point_above_center() {
		var center = new Position2D(0, 0);
		var point = new Position2D(0, -1);

		var actual = point.turnAround(center);

		assertEquals(new Position2D(-1, 0), actual);
	}

	@Test
	void should_turn_around_0_0_when_point_right_to_center() {
		var center = new Position2D(0, 0);
		var point = new Position2D(0, -1);

		var actual = point.turnAround(center);

		assertEquals(new Position2D(-1, 0), actual);
	}

	@Test
	void should_turn_around_0_0_when_point_under_center() {
		var center = new Position2D(0, 0);
		var point = new Position2D(0, 1);

		var actual = point.turnAround(center);

		assertEquals(new Position2D(1, 0), actual);
	}

	@Test
	void should_turn_around_0_0_when_point_left_to_center() {
		var center = new Position2D(0, 0);
		var point = new Position2D(-1, 0);

		var actual = point.turnAround(center);

		assertEquals(new Position2D(0, 1), actual);
	}

	@Test
	void should_equate_to_itself_and_other_position_in_the_same_state() {
		var p1 = new Position2D(0, 0);
		var p2 = new Position2D(0, 0);

		assertEquals(p1, p1);
		assertEquals(p1, p2);
	}

	@Test
	void should_not_be_equals_when_differents_on_state_or_type() {
		var p1 = new Position2D(0, 0);
		var p2 = new Position2D(1, 0);
		var p3 = new Position2D(0, 1);

		assertNotEquals(p1, p2);
		assertNotEquals(p1, p3);
		assertNotEquals(p1, new Object());
	}
	
	@Test
	void should_return_0_when_no_contact() {
		var toCheck = new Position2D(0, 0);
		var set = Set.of(
				new Position2D(2, 0),
				new Position2D(2, 1),
				new Position2D(2, 3),
				new Position2D(-1, -1));
		
		assertEquals(0, toCheck.contactWith(set).size());
	}
	
	@Test
	void should_return_2_when_two_contacts() {
		var toCheck = new Position2D(4, 5);
		var set = Set.of(
				new Position2D(5, 5),
				new Position2D(0, 1),
				new Position2D(3, 5),
				new Position2D(1, 0));
		
		assertEquals(2, toCheck.contactWith(set).size());
	}

}
