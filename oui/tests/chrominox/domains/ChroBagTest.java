package chrominox.domains;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.NoSuchElementException;

import org.junit.jupiter.api.Test;

class ChroBagTest {
	
	@Test
	void should_init_by_copying_a_chrominoes_collection() {
		var bag = new ChroBag(List.of(
				new Chromino(TileType.CYAN, TileType.CAMELEON, TileType.RED),
				new Chromino(TileType.MAGENTA, TileType.CAMELEON, TileType.RED),
				new Chromino(TileType.RED, TileType.RED, TileType.YELLOW),
				new Chromino(TileType.CYAN, TileType.CYAN, TileType.CYAN),
				new Chromino(TileType.MAGENTA, TileType.RED, TileType.YELLOW),
				new Chromino(TileType.MAGENTA, TileType.GREEN, TileType.GREEN)
		));
		
		assertEquals(6, bag.size());
	}
	

	@Test
	void should_take_one_cameleon_chromino() {
		var bag = new ChroBag(List.of(
				new Chromino(TileType.CYAN, TileType.CAMELEON, TileType.RED),
				new Chromino(TileType.MAGENTA, TileType.CAMELEON, TileType.RED),
				new Chromino(TileType.RED, TileType.RED, TileType.YELLOW),
				new Chromino(TileType.CYAN, TileType.CYAN, TileType.CYAN),
				new Chromino(TileType.MAGENTA, TileType.RED, TileType.YELLOW),
				new Chromino(TileType.MAGENTA, TileType.GREEN, TileType.GREEN)
		));

		var actual = bag.takeCameleon();
		
		assertTrue(actual.isCameleon());
	}

	@Test
	void should_reduce_bag_when_takes_occur() {
		var bag = new ChroBag(List.of(
				new Chromino(TileType.CYAN, TileType.CAMELEON, TileType.RED),
				new Chromino(TileType.MAGENTA, TileType.CAMELEON, TileType.RED),
				new Chromino(TileType.RED, TileType.RED, TileType.YELLOW),
				new Chromino(TileType.CYAN, TileType.CYAN, TileType.CYAN),
				new Chromino(TileType.MAGENTA, TileType.RED, TileType.YELLOW),
				new Chromino(TileType.MAGENTA, TileType.GREEN, TileType.GREEN)
		));
		int before = bag.size();

		bag.takeCameleon();

		assertFalse(bag.isEmpty());
		assertEquals(before - 1, bag.size());
	}

	@Test
	void should_reduce_list_when_take() {
		var bag = new ChroBag(List.of(
				new Chromino(TileType.CYAN, TileType.CAMELEON, TileType.RED),
				new Chromino(TileType.MAGENTA, TileType.CAMELEON, TileType.RED),
				new Chromino(TileType.RED, TileType.RED, TileType.YELLOW),
				new Chromino(TileType.CYAN, TileType.CYAN, TileType.CYAN),
				new Chromino(TileType.MAGENTA, TileType.RED, TileType.YELLOW),
				new Chromino(TileType.MAGENTA, TileType.GREEN, TileType.GREEN)
		));
		int before = bag.size();

		bag.takeNext(5);


		assertFalse(bag.isEmpty());
		assertEquals(before - 5, bag.size());
	}

	@Test
	void should_reduce_list_when_multiple_take() {
		var bag = new ChroBag(List.of(
				new Chromino(TileType.CYAN, TileType.CAMELEON, TileType.RED),
				new Chromino(TileType.MAGENTA, TileType.CAMELEON, TileType.RED),
				new Chromino(TileType.RED, TileType.RED, TileType.YELLOW),
				new Chromino(TileType.CYAN, TileType.CYAN, TileType.CYAN),
				new Chromino(TileType.MAGENTA, TileType.RED, TileType.YELLOW),
				new Chromino(TileType.MAGENTA, TileType.GREEN, TileType.GREEN)
		));
		int before = bag.size();

		bag.takeNext();
		bag.takeNext();
		bag.takeNext();

		assertFalse(bag.isEmpty());
		assertEquals(before - 3, bag.size());
	}

	@Test
	void should_throw_exception_when_no_cameleon() {
		var bag = new ChroBag(List.of(
				new Chromino(TileType.RED, TileType.RED, TileType.YELLOW),
				new Chromino(TileType.CYAN, TileType.CYAN, TileType.CYAN),
				new Chromino(TileType.MAGENTA, TileType.RED, TileType.YELLOW),
				new Chromino(TileType.MAGENTA, TileType.GREEN, TileType.GREEN)
		));

		assertThrows(NoSuchElementException.class, () -> bag.takeCameleon());
	}

	@Test
	void should_tell_when_empty() {
		var bag = new ChroBag(
				List.of(
						new Chromino(TileType.CYAN, TileType.CAMELEON, TileType.RED)
				)
		);

		bag.takeNext();

		assertTrue(bag.isEmpty());
	}

}
