package chrominox.supervisors;

import java.util.*;

import chrominox.domains.ChroGameFactory;
import chrominox.domains.Player;
import chrominox.supervisors.commons.ViewId;

/**
 * Affiche les scores des joueurs et désigne le vainqueur.
 * */
public class GameOverSupervisor extends Supervisor {
	
	private static final String WINNER = "Le gagnant est %s avec %d points !";
	private static final String EQUALTITY = "%s gagnent à égalité avec %d points !";
	
	private final ChroGameFactory factory;
	private GameOverView view;
	
	/**
	 * Constructeur.
	 * 
	 * @param factory La factory qui va se chrager de créer la partie
	 */
	public GameOverSupervisor(ChroGameFactory factory) {
		this.factory = Objects.requireNonNull(factory);
	}

	/**
	 * Change la vue.
	 * 
	 * @param view vue de fin de partie
	 */
	public void setView(GameOverView view) {
		this.view = view;
	}
	
	/**
	 * {@inheritDoc}
	 * */
	@Override
	public void onEnter(ViewId fromView) {
		if(fromView == ViewId.PLAY_GAME) {
			this.view.startDraw();
			
			var game = factory.getGame();
			game.removeRemainingPoints();
			
			displayScore(game.getPlayers());
			
			if (hasSingleWinner(game.getPlayers())) {
				var winner = findWinner(game.getPlayers());
				this.view.setWinner(WINNER.formatted(winner.getName(), winner.getScore()));
			} else {
				this.view.setWinner(buildWinnersMessage(game.getPlayers()));
			}
			
			this.view.endDraw();
		}
	}

	private Player findWinner(Iterable<Player> players) {
		int maxScore = Integer.MIN_VALUE;
		Player singleWinner = null;
		
		for(var player : players) {
			if(player.getScore() > maxScore) {
				maxScore = player.getScore();
				singleWinner = player;
			}
		}
		
		return singleWinner;
	}

	private boolean hasSingleWinner(Iterable<Player> players) {
		int maxScore = Integer.MIN_VALUE;
		int playersWithMaxScore = 0;
		
		for(var player : players) {
			if(player.getScore() > maxScore) {
				maxScore = player.getScore();
				playersWithMaxScore = 1;
			} else if(player.getScore() == maxScore) {
				playersWithMaxScore += 1;
			}
		}
		
		return playersWithMaxScore == 1;
	}

	private void displayScore(Iterable<Player> winners) {
		for (Player player : winners) {
			this.view.addScore(player.getName(), player.getScore(), player.getPlayerColor().toUpperCase());
		}
	}

	private String buildWinnersMessage(Iterable<Player> winners) {
		var joiner = new StringJoiner(" & ");
		var score = 0;
		
		for (var player : winners) {
			joiner.add(player.getName());
			score = player.getScore();
		}
		
		return EQUALTITY.formatted(joiner.toString(), score);
	}

	/**
	 * Appelée par la vue quand l'utilisateur souhaite revenir au menu principal.
	 * */
	public void onGoToMainMenu() {
		view.goTo(ViewId.MAIN_MENU);
	}
}
