package chrominox.supervisors;

import java.util.Objects;

import chrominox.domains.*;
import chrominox.domains.games.AbstractChroGame;
import chrominox.supervisors.PlayGameView.ViewMode;
import chrominox.supervisors.commons.ViewId;

/**
 * Cette classe représente le superviseur de jeu
 */
public class PlayGameSupervisor extends Supervisor {

	private static final String BORDER = "BLACK";
	private static final String CHANGE_PLAYER = "Au tour de ";
	private static final String SCORE_PLAYER = "Score de %s: %d.";
	private static final String ALREADY_PICKED = "Vous ne pouvez pas piocher une deuxième fois";
	private static final String HAVE_TO_PICK = "Vous devez piocher un chromino ou en poser un pour passer votre tour";
		

	private final ChroGameFactory factory;
	private AbstractChroGame game;
	private PlayGameView view;

	/**
	 * Constructeur du superviseur du jeu.
	 * 
	 * @param factory La factory qui va se chrager de créer la partie
	 */
	public PlayGameSupervisor(ChroGameFactory factory) {
		this.factory = factory;
	}

	public void setView(PlayGameView view) {
		this.view = Objects.requireNonNull(view);
	}

	@Override
	public void onEnter(ViewId fromScreen) {
		if (fromScreen == ViewId.MAIN_MENU) {
			this.game = factory.getGame();
			this.view.addMessage(CHANGE_PLAYER + game.getActivePlayer().getName());
		}

		draw();
	}

	private void draw() {
		if(game == null) {
			return;
		}

		view.startDraw();

		drawBoard();
		drawHand(game.getActivePlayer());

		view.endDraw();
	}

	private void drawBoard() {
		for (var point : game.eachPosition()) {
			view.addToBoard(game.getTileAt(point).toString(), BORDER, point.getY(), point.getX());
		}

		drawSelectedChromino(game.getActivePlayer());
	}

	private void drawSelectedChromino(Player activePlayer) {
		if (activePlayer.hasSelectedChromino()) {
			var selectedChromino = activePlayer.getSelectedChromino();
			var selectedCoordinate = activePlayer.getSelectedCoordinate();
			addToBoard(selectedCoordinate, selectedChromino);
		}
	}

	private void addToBoard(Coordinate coord, Chromino chromino) {
		for(var i = 0; i < 3; ++i) {
			var position = coord.getPositionAt(i);
			view.addToBoard(chromino.getColorAt(i), BORDER, position.getY(), position.getX());
		}
	}

	private void drawHand(Player activePlayer) {
		for (Chromino chromino : activePlayer.getHand()) {
			var color = chromino.equals(activePlayer.getSelectedChromino()) ? 
					activePlayer.getPlayerColor() : BORDER;
			view.addToHand(chromino.getColorAt(0), chromino.getColorAt(1), chromino.getColorAt(2), color);
		}
	}

	/**
	 * Méthode appelée par la vue pour déplacer le chromino actif sur la mosaique de
	 * {@code dr} ligne et de {@code dc} colonnes.
	 */
	public void onMove(final int dr, final int dc) {
		game.move(dc, dr); // dr,dc <-> dc,dr quand on raisonne en x,y
		draw();
	}

	/**
	 * Méthode appelée par la vue pour effectuer une rotation de 90 du chromino
	 * actif.
	 */
	public void onRotate() {
		game.rotate();
		draw();
	}

	/**
	 * Méthode appelée par la vue quand le joueur souhaite ajouter son chromino à la
	 * mosaique.
	 */
	public void onConfirm() {
		ActionResult result = game.addSelectionToMosaic();

		if (result.equals(ActionResult.SUCCESS)) {
			moveNext();
			view.switchMode(ViewMode.HAND);

			draw();
		}

		if (!result.toString().isEmpty()) {
			view.addMessage(result.toString());
		}
	}

	/**
	 * Méthode appelée par la vue quand le joueur souhaite passer son tour.
	 */
	public void onPass() {
		if (game.hasPickedChromino()) {
			game.pass();
			moveNext();
		} else {
			view.addMessage(HAVE_TO_PICK);
		}
	}
	
	private void moveNext() {
		if (game.isOver()) {
			view.endDraw();
			view.goTo(ViewId.END_GAME);
		} else {
			game.tryToClearRound();

			displayScore(game.getActivePlayer());
			draw();
		}
	}

	/**
	 * Permet d'afficher les scores des joueurs.
	 */
	private void displayScore(Player activePlayer) {
		this.view.addMessage(CHANGE_PLAYER + activePlayer.getName());
		StringBuilder builder = new StringBuilder();
		for (Player player : game.getPlayers()) {
			builder.append(SCORE_PLAYER.formatted(player.getName(), player.getScore())).append(" ");
		}
		
		this.view.addMessage(builder.toString());
	}

	/**
	 * Appelée par la vue quand le joueur souhaite passer au chromino suivant.
	 */
	public void onSelectNextPiece() {
		game.selectNext();
		draw();
	}

	/**
	 * Appelée dans le mode {@code BOARD} si le joueur souhaite changer de pièce.
	 */
	public void onBack() {
		game.getActivePlayer().resetSelectionCoordinate();
		view.switchMode(ViewMode.HAND);
		draw();
	}

	/**
	 * Appelée si le joueur souhaite piocher un nouveau chromino
	 */
	public void onPick() {
		if (!game.hasPickedChromino()) {
			game.pickChromino();
			view.switchMode(ViewMode.BOARD);
			draw();
		} else {
			view.addMessage(ALREADY_PICKED);
		}
	}

	/**
	 * Appelée dans le mode {@code HAND} si le joueur a choisi son chromino.
	 */
	public void onPieceSelected() {
		game.confirmSelection();
		view.switchMode(ViewMode.BOARD);
		draw();
	}

}
