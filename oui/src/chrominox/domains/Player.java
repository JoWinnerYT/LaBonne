package chrominox.domains;

import java.util.*;

/**
 * Spécifie le comportement attendu d'un joueur de chrominox.
 */
public interface Player {
	/**
	 * Retourne le nom du joueur
	 */
	String getName();

	/**
	 * Récupère le chromino sélectionné de ce joueur.
	 *
	 */
	Chromino getSelectedChromino();

	/**
	 * Retourne les coordonnées du chromino sélectionné
	 */
	Coordinate getSelectedCoordinate();

	/**
	 * Récupère les chrominos de la main de ce joueur.
	 *
	 * @return une liste de chromino
	 */
	Iterable<Chromino> getHand();

	/**
	 * Retourne {@code true} si la main de ce joueur est vide.
	 * */
	boolean isHandEmpty();

	/**
	 * Retourne le score de ce joueur.
	 */
	int getScore();

	/**
	 * Retourne la couleur de ce joueur.
	 */
	String getPlayerColor();

	/**
	 * Ajoute les chrominoes reçus en argument à la main de ce joueur et met ce joueur en attente d'une sélection.
	 * */
	void onGameStarted(Collection<Chromino> chrominoes);

	/**
	 * Ajoute le chromino à la main de ce joueur et sélectionne ce chromino
	 *
	 */
	void accept(Chromino chromino);

	/**
	 * Détermine si le joueur a une coordonnée active sur le plateau lors du
	 * placement.
	 * 
	 * @return vrai si la coordonnée active est différente de {@code Coordinate.UNKNOWN}
	 */
	boolean hasSelectedChromino();

	/**
	 * Remet ce joueur en attente d'une sélection.
	 */
	void resetSelectionCoordinate();

	/**
	 * Sélectionne le chromino suivant de sa main
	 */
	void selectNext();

	/**
	 * Initialise les coordonnées du chromino sélectionné et met le joueur en état de placement.
	 */
	void confirmSelection();


	/**
	 * Ajoute ou retire des points au score de ce joueur.
	 * <p>
	 * Si ce dernier possède une main non-vide, supprime le chromino
	 * actif en cas de score positif.
	 * </p>
	 *
	 * @param points nombre de points à ajouter
	 */
	void updateScore(int points);


	/**
	 * Déplace le chromino actif
	 * */
	void move(int x, int y);

	/**
	 * Effectue une rotation sur les coordonnées du chromino actif.
	 * */
	void rotate();
}
