package chrominox.domains.players;

import chrominox.domains.*;

import java.util.*;

/**
 * Représente un joueur de chromino.
 */
public final class ChroPlayer implements Player {
	//TODO: tester la classe ChroPlayers
	private static final String NO_NAME = "NO_NAME";
	private static final String DEFAULT_COLOR = "black";
	public static final Coordinate DEFAULT_COORDINATE = new Coordinate(
			new Position2D(-1, 0),
			new Position2D(0, 0),
			new Position2D(1, 0));

	private final String name;
	private final String playerColor;

	private PlayerHand hand;
	private Coordinate selectionCoordinate;
	private int score;

	/**
	 * Crée un joueur avec un nom, une couleur de bordure lors de la sélection du
	 * chromino en main, et initialise la coordonnée active au centre.
	 * 
	 * @param name        le nom du joueur
	 * @param playerColor couleur de bordure du chromino lors de sa sélection
	 */
	public ChroPlayer(final String name, final String playerColor) {
		this.name = Objects.requireNonNullElse(name, NO_NAME);
		this.playerColor = Objects.requireNonNullElse(playerColor, DEFAULT_COLOR);
		this.hand = new PlayerHand();
		this.selectionCoordinate = Coordinate.UNKNOWN;
	}

	@Override
	public String getName() {
		return name;
	}

	@Override
	public String getPlayerColor() {
		return playerColor;
	}

	@Override
	public int getScore() {
		return score;
	}

	@Override
	public void updateScore(int newPoints) {
		score += newPoints;
		if(newPoints > 0 ) {
			hand.removeSelected();
			selectionCoordinate = Coordinate.UNKNOWN;
		}
	}

	@Override
	public Iterable<Chromino> getHand() {
		return hand;
	}

	@Override
	public boolean isHandEmpty() {
		return hand.size() == 0;
	}

	@Override
	public void onGameStarted(Collection<Chromino> chrominoes) {
		this.hand = new PlayerHand(chrominoes);
		this.score = 0;
		this.selectionCoordinate = Coordinate.UNKNOWN;
	}

	@Override
	public void accept(Chromino chromino) {
		hand.add(chromino);

		confirmSelection();
	}

	@Override
	public void selectNext() {
		hand.selectNext();
	}

	@Override
	public Chromino getSelectedChromino() {
		return hand.getSelected();
	}

	@Override
	public Coordinate getSelectedCoordinate() {
		return selectionCoordinate;
	}

	@Override
	public void confirmSelection() {
		if(!isHandEmpty()) {
			this.selectionCoordinate = DEFAULT_COORDINATE;
		}
	}

	@Override
	public void resetSelectionCoordinate() {
		this.selectionCoordinate = Coordinate.UNKNOWN;
	}

	@Override
	public void move(int dx, int dy) {
		if(hasSelectedChromino()) {
			this.selectionCoordinate = selectionCoordinate.move(dx, dy);
		}
	}

	@Override
	public void rotate() {
		if(hasSelectedChromino()) {
			this.selectionCoordinate = selectionCoordinate.rotate();
		}
	}

	@Override
	public boolean hasSelectedChromino() {
		return selectionCoordinate != Coordinate.UNKNOWN;
	}
}
