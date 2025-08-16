package chrominox.domains.players;

import chrominox.domains.*;

import java.util.*;

/**
 * Mémorise les joueurs d'une partie de chrominox et leurs actions pendant pendant les tours.
 * <p>
 *     Dans cette implémentation, le premier joueur est tiré au sort. L'implémentation gère un nombre
 *     quelconque de joueurs. On suppose qu'ils sont au minimum 1.
 * </p>
 * */
public class ChroPlayersRound implements ControlPlayersRound {
    private final List<Player> players;
    private final Set<Player> passedPlayer;
    private final Set<Player> confirmedPlayers ;

    private int activePlayerIndex = 0;

    /**
     * Construit un controleur de tours à partir de la collection de joueurs.
     * <p>
     *     Le constructeur sélectionne au hasard le premier joueur.
     * </p>
     * @throws NullPointerException si players vaut null
     * */
    public ChroPlayersRound(Collection<Player> players) {
        Objects.requireNonNull(players,"players cannot be null");

        this.players = List.copyOf(players);
        this.passedPlayer = new HashSet<>();
        this.confirmedPlayers = new HashSet<>();
        this.activePlayerIndex = (int)(Math.random()*players.size());
    }

    @Override
    public boolean hasAllPassed() {
        return passedPlayer.size() == players.size();
    }

    @Override
    public boolean hasAllPlayed() {
        return confirmedPlayers.size() + passedPlayer.size() == players.size();
    }

    @Override
    public Player getActivePlayer() {
        return players.get(activePlayerIndex);
    }

    @Override
    public void onChrominoAdded() {
        confirmedPlayers.add(players.get(activePlayerIndex));
        activePlayerIndex = (activePlayerIndex + 1) % players.size();
    }

    @Override
    public void onPass() {
        passedPlayer.add(players.get(activePlayerIndex));
        players.get(activePlayerIndex).resetSelectionCoordinate();
        activePlayerIndex = (activePlayerIndex + 1) % players.size();
    }

    @Override
    public void tryToClearRound() {
        if(hasAllPlayed()) {
            confirmedPlayers.clear();
            passedPlayer.clear();
        }
    }

    @Override
    public Iterator<Player> iterator() {
        return players.iterator();
    }
}
