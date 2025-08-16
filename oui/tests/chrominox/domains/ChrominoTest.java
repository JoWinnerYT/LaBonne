package chrominox.domains;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ChrominoTest {

	/*
	 * Test de equals()
	 */
	
	@Test
	void should_equates_two_identical_chrominoes() {
		var c1 = new Chromino(TileType.RED, TileType.RED, TileType.CYAN);
		var c2 = new Chromino(TileType.RED, TileType.RED, TileType.CYAN);

		assertTrue(c1.equals(c1));
		assertEquals(c1, c2);
		assertEquals(c2, c1);
	}
	
	@Test
	void should_equates_two_reversed_chrominoes() {
		var c1 = new Chromino(TileType.RED, TileType.RED, TileType.CYAN);
		var c2 = new Chromino(TileType.CYAN, TileType.RED, TileType.RED);
		
		assertEquals(c1, c2);
	}
	
	@Test
	void should_not_equates_different_chrominoes() {
		var c1 = new Chromino(TileType.RED, TileType.CYAN, TileType.CYAN);
		var c2 = new Chromino(TileType.CYAN, TileType.RED, TileType.RED);
		var c3 = new Chromino(TileType.CYAN, TileType.RED, TileType.GREEN);

		assertNotEquals(c1, c2);
		assertNotEquals(c2, c1);
		assertNotEquals(c2, c3);
		assertNotEquals(c3, c2);
	}
	
	@Test
	void should_declare_undefined_and_wrond_typed_object_not_be_equal() {
		var c1 = new Chromino(TileType.RED, TileType.CYAN, TileType.CYAN);

        assertFalse(c1.equals(null));
        assertFalse(c1.equals(new Object()));
	}
	
	@Test
	void should_get_same_hash_code_when_equals() {
		var c1 = new Chromino(TileType.RED, TileType.RED, TileType.CYAN);
		var c2 = new Chromino(TileType.RED, TileType.RED, TileType.CYAN);
		
		assertEquals(c1.hashCode(), c2.hashCode());
	}
	
	@Test
	void should_get_same_hash_code_when_equals_but_reversed() {
		var c1 = new Chromino(TileType.RED, TileType.RED, TileType.CYAN);
		var c2 = new Chromino(TileType.CYAN, TileType.RED, TileType.RED);
		
		assertEquals(c1.hashCode(), c2.hashCode());
	}

	@Test
	void should_declare_cameleon_when_cameleon_in_center_and_unique_tiles() {
		var actual = new Chromino(TileType.RED, TileType.CAMELEON, TileType.GREEN);
		
		assertTrue(actual.isCameleon());
	}
	
	@Test
	void should_not_be_cameleon_when_cameleon_in_center_but_not_unique() {
		var actual = new Chromino(TileType.RED, TileType.CAMELEON, TileType.CAMELEON);
		var actual2 = new Chromino(TileType.YELLOW, TileType.CAMELEON, TileType.YELLOW);

		assertFalse(actual.isCameleon());
		assertFalse(actual2.isCameleon());
	}
	
	@Test
	void should_not_be_cameleon_when_cameleon_not_in_center_but_unique() {
		var actual = new Chromino(TileType.RED, TileType.GREEN, TileType.CAMELEON);
		
		assertFalse(actual.isCameleon());
	}
	
	/*
	 * Test de hasDifferentTiles()
	 */
	
	@Test
	void should_be_false_when_similar_tiles() {
		var c1 = new Chromino(TileType.RED, TileType.CYAN, TileType.CYAN);
		assertFalse(c1.hasDifferentTiles());
	}
	
	@Test
	void should_be_true_when_different_tiles() {
		var c1 = new Chromino(TileType.RED, TileType.CYAN, TileType.GREEN);
		assertTrue(c1.hasDifferentTiles());
	}
	
	/*
	 * Test de getColorAt()
	 */
	
	@Test
	void should_get_color_when_in_index() {
		var c1 = new Chromino(TileType.RED, TileType.CYAN, TileType.CYAN);
		
		assertEquals(c1.getColorAt(0), TileType.RED.toString());
	}
	
	@Test
	void should_throw_exception_when_init_with_null() {
		assertThrows(IllegalArgumentException.class, () -> new Chromino(null, TileType.RED, TileType.CYAN));
		assertThrows(IllegalArgumentException.class, () -> new Chromino(TileType.RED, null, TileType.CYAN));
		assertThrows(IllegalArgumentException.class, () -> new Chromino(TileType.RED, TileType.CYAN, null));
	}
	
	@Test
	void should_return_correct_string() {
		var c1 = new Chromino(TileType.RED, TileType.YELLOW, TileType.CYAN);
		
		assertTrue(c1.toString().startsWith("[RED"));
		assertTrue(c1.toString().contains("YELLOW"));
		assertTrue(c1.toString().endsWith("CYAN]"));
	}
	
	@Test
	void should_return_1_when_points_on_monochromino() {
		assertEquals(1, new Chromino(TileType.CYAN, TileType.CYAN, TileType.CYAN).getPoints());
	}
	
	@Test
	void should_return_2_when_points_on_duochromino() {
		assertEquals(2, new Chromino(TileType.CYAN, TileType.RED, TileType.CYAN).getPoints());
	}

	@Test
	void should_return_3_when_points_on_trichromino() {
		assertEquals(3, new Chromino(TileType.CYAN, TileType.CAMELEON, TileType.RED).getPoints());
	}

}
