package chrominox.domains.games;

import chrominox.domains.*;

/**
 * Définit les règles spécifiques à une partie rapide.
 * <p>
 * Une partie rapide distribue 5 chrominos aux joueurs. Elle se termine
 * si le sac est vide ou si tous les joueurs ont passé pendant un tour.
 * </p>
 * */
public class QuickChroGame extends AbstractChroGame{
	/**
	 * Construit une partie rapide à l'aide d'un sac et des joueurs.
	 * */
    public QuickChroGame(ChroBag chroBag, ControlPlayersRound players) {
        super(chroBag, 5, players);
    }

    /**
     * Retourne vrai si le sac est vide ou si tous les joueurs ont passé pendant un tour.
     * */
    @Override
    protected boolean endedByRound(Bag bag, ControlPlayersRound players) {
        return bag.isEmpty() || players.hasAllPassed();
    }
}
