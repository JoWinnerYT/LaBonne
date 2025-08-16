package chrominox.domains;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

import org.junit.jupiter.api.Test;

/**
 * Valide la classe Coordinate
 * @See {@link Coordinate}
 * */
class CoordinateTest {

	private static final List<Position2D> POSITION_2_D = List.of(new Position2D(0, 0), new Position2D(1, 0), new Position2D(-1, 0), new Position2D(0, 1),
			new Position2D(1, 1), new Position2D(0, -1));

	@Test
	void should_not_collide_when_different() {
		var c1 = new Coordinate(POSITION_2_D.get(0), POSITION_2_D.get(1), POSITION_2_D.get(2));
		var c2 = new Coordinate(POSITION_2_D.get(3), POSITION_2_D.get(4), POSITION_2_D.get(5));

		assertFalse(c1.collideWith(c2));
		assertFalse(c2.collideWith(c1));
	}

	@Test
	void should_collide_when_one_in_commun() {
		var c1 = new Coordinate(POSITION_2_D.get(0), POSITION_2_D.get(1), POSITION_2_D.get(2));
		var c2 = new Coordinate(POSITION_2_D.get(2), POSITION_2_D.get(4), POSITION_2_D.get(5));

		assertTrue(c1.collideWith(c2));
		assertTrue(c2.collideWith(c1));
	}

	@Test
	void should_collide_when_two_in_commun() {
		var c1 = new Coordinate(POSITION_2_D.get(0), POSITION_2_D.get(1), POSITION_2_D.get(2));
		var c2 = new Coordinate(POSITION_2_D.get(2), POSITION_2_D.get(1), POSITION_2_D.get(5));

		assertTrue(c1.collideWith(c2));
		assertTrue(c2.collideWith(c1));
	}

	@Test
	void should_move() {
		var coord = new Coordinate(new Position2D(1, 0), new Position2D(0, 0), new Position2D(-1, 0));

		var expected = new Coordinate(new Position2D(-2, 1), new Position2D(-3, 1), new Position2D(-4, 1));

		var actual = coord.move(-3, 1);

		assertEquals(expected, actual);
	}

	@Test
	void should_rotate() {
		var coord = new Coordinate(new Position2D(1, 0), new Position2D(0, 0), new Position2D(-1, 0));
		var expected = new Coordinate(new Position2D(0, -1), new Position2D(0, 0), new Position2D(0, 1));

		var actual = coord.rotate();

		assertEquals(expected, actual);
	}

	@Test
	void should_be_same_when_rotate_4_times() {
		var coord = new Coordinate(new Position2D(1, 0), new Position2D(0, 0), new Position2D(-1, 0));
		var expected = new Coordinate(new Position2D(1, 0), new Position2D(0, 0), new Position2D(-1, 0));

		var actual = coord.rotate().rotate().rotate().rotate();

		assertEquals(expected, actual);
	}

	@Test
	void should_get_equals_when_same_hascode() {
		var actual = new Coordinate(new Position2D(1, 0), new Position2D(0, 0), new Position2D(-1, 0));
		var other = new Coordinate(new Position2D(1, 0), new Position2D(0, 0), new Position2D(-1, 0));

		assertEquals(actual.hashCode(), other.hashCode());
		assertEquals(actual, other);
		assertEquals(actual, actual);
	}

	@Test
	void should_not_be_equals() {
		var actual = new Coordinate(new Position2D(1, 0), new Position2D(0, 0), new Position2D(-1, 0));
		var expected = new Coordinate(new Position2D(0, 1), new Position2D(0, 0), new Position2D(0, -1));

		assertNotEquals(actual, expected);
		assertNotEquals(actual, null);
		assertNotEquals(actual, new Object());
	}

	@Test
	void should_return_correct_string() {
		var actual = new Coordinate(new Position2D(1, 0), new Position2D(0, 0), new Position2D(-1, 0));

		assertEquals("[(1;0), (0;0), (-1;0)]", actual.toString());
	}

	@Test
	void should_return_correct_index_of_point() {
		var actual = new Coordinate(new Position2D(1, 0), new Position2D(0, 0), new Position2D(-1, 0));

		assertEquals(0, actual.indexOf(new Position2D(1, 0)));
		assertEquals(1, actual.indexOf(new Position2D(0, 0)));
		assertEquals(2, actual.indexOf(new Position2D(-1, 0)));

		assertEquals(-1, actual.indexOf(new Position2D(-1, 1)));
	}

	@Test
	void should_tell_if_it_contains_point() {
		var coord = new Coordinate(new Position2D(1, 0), new Position2D(0, 0), new Position2D(-1, 0));

		assertTrue(coord.contains(new Position2D(1, 0)));
		assertTrue(coord.contains(new Position2D(0, 0)));
		assertTrue(coord.contains(new Position2D(-1, 0)));

		assertFalse(coord.contains(new Position2D(-1, 1)));
	}

	@Test
	void should_be_iterable_on_its_points() {
		var coord = new Coordinate(new Position2D(2, 2), new Position2D(1, 2), new Position2D(0, 2));

		var expected = List.of(new Position2D(2, 2), new Position2D(1, 2), new Position2D(0, 2));

		assertIterableEquals(expected, coord);
	}

}
