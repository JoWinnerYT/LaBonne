package chrominox.domains.games;

import chrominox.domains.*;
import chrominox.domains.players.ChroPlayer;
import chrominox.domains.players.ChroPlayersRound;

import java.util.*;

/**
 * Gère la création de parties normales ou rapides de chrominox.
 */
public final class DefaultChroGameFactory implements ChroGameFactory {
	private final ChrominoGenerator generator;
    private AbstractChroGame game;

    /**
     * Construit une fabrique de parties avec un générateur à fournir.
     * */
	public DefaultChroGameFactory(ChrominoGenerator generator) {
		this.generator = Objects.requireNonNull(generator, "generator cannot be null");
	}

	@Override
	public void createGame(final GameType type) {
		var bag = new ChroBag(generator.generateChrominoes());
		var players = new ChroPlayersRound(List.of(
				new ChroPlayer("joueur 1", "orange"),
				new ChroPlayer("joueur 2", "pink")));

		this.game = switch (type) {
			case NORMAL -> new ClassicChroGame(bag, players);
			case QUICK ->  new QuickChroGame(bag, players);
		};
	}

	@Override
	public AbstractChroGame getGame() {
		return game;
	}
}
