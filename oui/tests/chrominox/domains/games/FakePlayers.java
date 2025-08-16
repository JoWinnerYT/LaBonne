package chrominox.domains.games;

import chrominox.domains.*;
import chrominox.domains.players.ChroPlayer;

import java.util.*;

/**
 * Implémentation factice où l'ordre des joueurs est toujours le même.
 * <p>
 *     Le joueur "p1" est toujours le premier à commencer la partie.
 *     Cette classe est destinée à supporter les tests unitaires.
 * </p>
 * */
public class FakePlayers implements ControlPlayersRound {

    private final List<Player> players = List.of(
            new ChroPlayer("p1", "orange"),
            new ChroPlayer("p2", "pink")
    );

    private final Set<Player> passedPlayer = new HashSet<>();
    private final Set<Player> confirmedPlayers = new HashSet<>();

    private int activePlayerIndex = 0;

    @Override
    public boolean hasAllPassed() {
        return passedPlayer.size() == players.size();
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
        activePlayerIndex = (activePlayerIndex + 1) % players.size();
    }

    @Override
    public void tryToClearRound() {
        confirmedPlayers.clear();
        passedPlayer.clear();
    }

    @Override
    public boolean hasAllPlayed() {
        return confirmedPlayers.size() + passedPlayer.size() == players.size();
    }

    @Override
    public Iterator<Player> iterator() {
        return players.iterator();
    }

    public int getScoreOf(String playerName) {
        if(playerName.equals("p1")) {
            return players.get(0).getScore();
        }

        if(playerName.equals("p2")) {
            return players.get(1).getScore();
        }

        throw new IllegalArgumentException("Invalid player name");
    }
}
