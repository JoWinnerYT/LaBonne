package chrominox.domains;

import chrominox.domains.games.AbstractChroGame;

/**
 * Interface de création de jeu
 */
public interface ChroGameFactory {
	
	/**
	 * Permet d'initialiser une partie.
	 * 
	 * @param type le mode de jeu sélectionné.
	 * @throws NullPointerException si type vaut {@code null}
	 */
	void createGame(GameType type);

	/**
	 * @return le jeu actuel
	 */
	AbstractChroGame getGame();

}
