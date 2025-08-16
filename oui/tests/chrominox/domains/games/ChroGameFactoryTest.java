package chrominox.domains.games;

import static org.junit.jupiter.api.Assertions.*;

import chrominox.domains.GameType;
import chrominox.domains.generators.FakeChrominoGenerator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ChroGameFactoryTest {

	private DefaultChroGameFactory gameFactory;
	private FakeChrominoGenerator generator;

	@BeforeEach
	void setUp () {
		generator = new FakeChrominoGenerator();
		gameFactory = new DefaultChroGameFactory(generator);
	}

	@Test
	void should_tell_the_generator_to_make_chrominoes_when_creating_normal_game() {
		gameFactory.createGame(GameType.NORMAL);

		assertTrue(generator.haveBeenCalledOneTime());
	}

	@Test
	void should_tell_the_generator_to_make_chrominoes_when_creating_quick_game() {
		gameFactory.createGame(GameType.QUICK);

		assertTrue(generator.haveBeenCalledOneTime());
	}

	@Test
	void should_return_the_last_created_game() {
		gameFactory.createGame(GameType.QUICK);

		var actual = gameFactory.getGame();

		assertNotNull(actual);
		assertSame(actual, gameFactory.getGame());
	}

}
