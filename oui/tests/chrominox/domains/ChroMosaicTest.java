package chrominox.domains;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

/**
 * Valide la classe ChroMosaic
 * 
 * @see {@link ChroMosaic}
 * */
class ChroMosaicTest {

	@Test
	void should_init_with_a_first_chromino() {
		var firstChromino = new Chromino(TileType.RED, TileType.CAMELEON, TileType.YELLOW);
		var mosaic = new ChroMosaic(firstChromino);

		assertEquals(firstChromino.getTileAt(0), mosaic.getTileAt(new Position2D(-1, 0)));
		assertEquals(firstChromino.getTileAt(1), mosaic.getTileAt(new Position2D(0, 0)));
		assertEquals(firstChromino.getTileAt(2), mosaic.getTileAt(new Position2D(1, 0)));
	}

	@Test
	void should_iterate_on_tiles_added_with_success() {
		var firstChromino = new Chromino(TileType.RED, TileType.CAMELEON, TileType.YELLOW);
		var secondChromino = new Chromino(TileType.RED, TileType.RED, TileType.YELLOW);
		var mosaic = new ChroMosaic(firstChromino);

		var result = mosaic.put(secondChromino, Coordinate.ofCenter(new Position2D(-1, -1)));

		assertEquals(ActionResult.SUCCESS, result);
		var expectedCoords = Set.of(
				new Position2D(-1, 0),
				new Position2D(0, 0),
				new Position2D(1, 0),
				new Position2D(-2, -1),
				new Position2D(-1, -1),
				new Position2D(0, -1));
		assertIterableEquals(expectedCoords, mosaic);
	}

	@Test
	void should_ignore_new_tiles_when_it_covers_another_tile() {
		var firstChromino = new Chromino(TileType.RED, TileType.CAMELEON, TileType.YELLOW);
		var secondChromino = new Chromino(TileType.RED, TileType.RED, TileType.YELLOW);
		var mosaic = new ChroMosaic(firstChromino);

		var result = mosaic.put(secondChromino, Coordinate.ofCenter(new Position2D(-1, 0)));

		assertEquals(ActionResult.ON_OTHER_CHROMINO, result);
		var expectedCoords = Set.of(
				new Position2D(-1, 0),
				new Position2D(0, 0),
				new Position2D(1, 0));
		assertIterableEquals(expectedCoords, mosaic);
	}

	@Test
	void should_ignore_new_tiles_when_there_are_not_enough_contact() {
		var firstChromino = new Chromino(TileType.RED, TileType.CAMELEON, TileType.YELLOW);
		var secondChromino = new Chromino(TileType.RED, TileType.RED, TileType.YELLOW);
		var mosaic = new ChroMosaic(firstChromino);

		var result = mosaic.put(secondChromino, Coordinate.ofCenterVertical(new Position2D(1, -2)));

		assertEquals(ActionResult.AT_LEAST_TWO, result);
		var expectedCoords = Set.of(
				new Position2D(-1, 0),
				new Position2D(0, 0),
				new Position2D(1, 0));
		assertIterableEquals(expectedCoords, mosaic);
	}

	@Test
	void should_ignore_new_tiles_when_something_is_wrong_with_the_tile_matching() {
		var firstChromino = new Chromino(TileType.RED, TileType.CAMELEON, TileType.CYAN);
		var secondChromino = new Chromino(TileType.RED, TileType.RED, TileType.YELLOW);
		var mosaic = new ChroMosaic(firstChromino);

		var result = mosaic.put(secondChromino, Coordinate.ofCenter(new Position2D(0, -1)));

		assertEquals(ActionResult.ONE_TILE_WRONG, result);
		var expectedCoords = Set.of(
				new Position2D(-1, 0),
				new Position2D(0, 0),
				new Position2D(1, 0));
		assertIterableEquals(expectedCoords, mosaic);
	}

	@Test
	void should_ignore_new_tile_when_no_contact() {
		var firstChromino = new Chromino(TileType.RED, TileType.CAMELEON, TileType.YELLOW);
		var secondChromino = new Chromino(TileType.RED, TileType.RED, TileType.YELLOW);
		var mosaic = new ChroMosaic(firstChromino);

		var result = mosaic.put(secondChromino, Coordinate.ofCenter(new Position2D(4, -4)));

		assertEquals(ActionResult.AT_LEAST_TWO, result);
		var expectedCoords = Set.of(
				new Position2D(-1, 0),
				new Position2D(0, 0),
				new Position2D(1, 0));
		assertIterableEquals(expectedCoords, mosaic);
	}

	@Test
	void should_compute_points_for_each_chomino_it_contains() {
		var firstChromino = new Chromino(TileType.CYAN, TileType.CAMELEON, TileType.RED);
		var secondChromino = new Chromino(TileType.CYAN, TileType.CYAN, TileType.CYAN);
		var mosaic = new ChroMosaic(firstChromino);
		var secondChrominoCoordinate = Coordinate.ofCenter(new Position2D(-1, -1));

		mosaic.put(secondChromino, secondChrominoCoordinate);

		assertEquals(1 + 3 + 3, mosaic.computePointsFor(secondChromino,secondChrominoCoordinate));
	}

	@Test
	void should_compute_points_for_each_chomino_it_contains_2() {
		var firstChromino = new Chromino(TileType.CYAN, TileType.CAMELEON, TileType.RED);
		var secondChromino = new Chromino(TileType.CYAN, TileType.CYAN, TileType.CYAN);
		var thirdChromino = new Chromino(TileType.RED, TileType.RED, TileType.MAGENTA);
		var mosaic = new ChroMosaic(firstChromino);
		mosaic.put(secondChromino, Coordinate.ofCenter(new Position2D(-1, -1)));
		mosaic.put(thirdChromino, Coordinate.ofCenter(new Position2D(1, 1)));

		assertEquals(2 + 3 + 3, mosaic.computePointsFor(thirdChromino,Coordinate.ofCenter(new Position2D(1, 1))));
	}

	@Test
	void should_compute_points_for_each_chomino_it_contains_3() {
		var firstChromino = new Chromino(TileType.CYAN, TileType.CAMELEON, TileType.RED);
		var secondChromino = new Chromino(TileType.CYAN, TileType.CYAN, TileType.CYAN);
		var thirdChromino = new Chromino(TileType.RED, TileType.RED, TileType.MAGENTA);
		var fourthChromino = new Chromino(TileType.RED, TileType.CAMELEON, TileType.MAGENTA);

		var mosaic = new ChroMosaic(firstChromino);
		mosaic.put(secondChromino, Coordinate.ofCenter(new Position2D(-1, -1)));
		mosaic.put(thirdChromino, Coordinate.ofCenter(new Position2D(1, 1)));
		mosaic.put(fourthChromino, Coordinate.ofCenter(new Position2D(1, 2)));

		assertEquals(3 + 2 + 2 + 2, mosaic.computePointsFor(fourthChromino,Coordinate.ofCenter(new Position2D(1, 2))));
	}

}
