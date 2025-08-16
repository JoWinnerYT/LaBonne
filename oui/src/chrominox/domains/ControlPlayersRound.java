package chrominox.domains;

/**
 * Spécifie comment contrôler le tour entre les joueurs.
 * <p>
 * Applique en particulier des règles quand un chromino a été posé ou qu'un joueur a passé
 * son tour.
 * </p>
 * */
public interface ControlPlayersRound extends Iterable<Player> {
    /**
     * Retourne {@code true} si tous les joueurs ont passé pendant ce round.
     * */
    boolean hasAllPassed();

    /**
     * Retourne vrai si tous les joueurs ont joué pendant ce tour.
     * */
    boolean hasAllPlayed();
    
    /**
     * Retourne le joueur qui a la main.
     * */
    Player getActivePlayer();

    /**
     * Méthode à appeler quand un joueur a posé un chromino avec succès.
     * */
    void onChrominoAdded();

    /**
     * Méthode à appeler quand un joueur a passé son tour.
     * */
    void onPass();

    /**
     * Méthode à appeler pour essayer de remettre les compteurs à zéro entre deux tours.
     * <p>
     * Quand tous les joueurs ont joué, cette méthode devrait retourner faux pour tout appel
     * à hasAllPlayed et hasAllPassed, tant qu'il reste des joueurs qui doivent encore jouer ce tour.
     * */
    void tryToClearRound();
}
