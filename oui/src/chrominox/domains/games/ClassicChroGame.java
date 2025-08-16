package chrominox.domains.games;

import chrominox.domains.Bag;
import chrominox.domains.ControlPlayersRound;

/**
 * Définit les règles spécifiques à une partie classique.
 * <p>
 * Une partie classique distribue 10 chrominos aux joueurs. Elle se termine
 * si le sac est vide et si tous les joueurs ont passé pendant un tour.
 * </p>
 * */
public class ClassicChroGame extends AbstractChroGame{
	/**
	 * Construit une partie classique avec un sac et des joueurs.
	 * */
    public ClassicChroGame(Bag bag, ControlPlayersRound players) {
        super(bag, 10, players);
    }

    /**
     * Retourne vrai si le sac est vide <strong>et</strong> si tous les joueurs ont passé pendant un tour.
     * */
    @Override
    protected boolean endedByRound(Bag bag, ControlPlayersRound players) {
        return bag.isEmpty() && players.hasAllPlayed();
    }
}
