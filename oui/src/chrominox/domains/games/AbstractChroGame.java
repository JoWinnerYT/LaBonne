package chrominox.domains.games;

import chrominox.domains.*;

import java.util.*;

/**
 * Classe abstraite rassemblant les opérations communes aux parties classiques et rapides.
 * <p>
 * Seule la règle de fin de partie est à concrétiser dans les sous-classes.
 * </p>
 * */
public abstract class AbstractChroGame {
    private final ChroMosaic mosaic;
    private final Bag bag;
    private final ControlPlayersRound players;

    private boolean havePickedChromino;

    /**
     * Initialise une partie et distribue les chrominos aux joueurs.
     *
     * @param bag      Sac contenant des chrominos
     * @param handSize la taille des mains des joueurs
     * @param players  les joueurs de la partie
     */
    protected AbstractChroGame(final Bag bag, final int handSize, final ControlPlayersRound players) {
        this.bag = Objects.requireNonNull(bag, "bag must not be null");
        this.mosaic = new ChroMosaic(bag.takeCameleon());
        this.players = Objects.requireNonNull(players, "players must not be null");
        for (final var player : this.players) {
            player.onGameStarted(bag.takeNext(handSize));
        }

        this.havePickedChromino = false;
    }


    /**
     * Vérifie si la partie doit se terminer.
     */
    public boolean isOver() {
        return endedByEmptyHand() || endedByRound(bag, players);
    }

    /**
     * Vérifie si la partie doit se terminer car un joueur n'a plus de chromino en
     * main.
     *
     * @return {@code true} si la partie doit se terminer
     */
    private boolean endedByEmptyHand() {
        if (players.hasAllPlayed()) {
            for (Player player : players) {
                if (player.isHandEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Vérifie si la partie doit se terminer ou non.
     */
    protected abstract boolean endedByRound(Bag bag, ControlPlayersRound players);


    /**
     * @return {@code true} si on autorise la pioche d'un chromino
     */
    public boolean hasPickedChromino() {
        return havePickedChromino;
    }

    /**
     * Retourne le joueur qui a la main pendant le tour.
     * */
    public Player getActivePlayer() {
        return players.getActivePlayer();
    }

    /**
     * Retourne un itérable sur les joueurs.
     * */
    public Iterable<Player> getPlayers() {
        return this.players;
    }

    /**
     * Ajoute le chromino sélectionné à la mosaïque aux coordonnées sélectionnées.
     */
    public ActionResult addSelectionToMosaic() {
        var activePlayer = players.getActivePlayer();
        var actionResult = this.mosaic.put(activePlayer.getSelectedChromino(), activePlayer.getSelectedCoordinate());

        if (actionResult == ActionResult.SUCCESS) {
            activePlayer.updateScore(mosaic.computePointsFor(activePlayer.getSelectedChromino(), activePlayer.getSelectedCoordinate()));
            havePickedChromino = false;
            players.onChrominoAdded();
        }

        return actionResult;
    }

    /**
     * Fais piocher un chromino au joueur actuel.
     */
    public boolean pickChromino() {
        var canPick = !this.havePickedChromino;

        if (canPick) {
            var activePlayer = players.getActivePlayer();
            activePlayer.accept(bag.takeNext());
            this.havePickedChromino = true;
        }

        return canPick;
    }

    /**
     * Permet de retirer à tous les joueurs la valeur des chrominos restant.
     */
    public void removeRemainingPoints() {
        for (Player player : players) {
            int toRemove = 0;
            for (Chromino chromino : player.getHand()) {
                toRemove += chromino.getPoints();
            }
            player.updateScore(-toRemove);
        }

    }

    /**
     * Retourne les points qui sont occupés par une tuile.
     **/
    public Iterable<Position2D> eachPosition() {
        return mosaic;
    }

    /**
     * Retourne le type de tuile associé au point ou null.
     * */
    public TileType getTileAt(final Position2D position2D) {
        return mosaic.getTileAt(position2D);
    }

    /**
     * Déplace le chromino du joueur actif de dx cases horizontalement, et de dy cases verticalement.
     * */
    public void move(int dx, int dy) {
        var activePlayer = players.getActivePlayer();
        activePlayer.move(dx, dy);
    }

    /**
     * Effectue une rotation de 90° du chromino du joueur actif. 
     * */
    public void rotate() {
        var activePlayer = players.getActivePlayer();
        activePlayer.rotate();
    }

    /**
     * Sélectionne le chromino suivant dans la main du joueur actif.
     * */
    public void selectNext() {
        var activePlayer = players.getActivePlayer();
        activePlayer.selectNext();
    }

    /**
     * Verrouille le chromino sélectionné par le joueur actif.
     * */
    public void confirmSelection() {
        var activePlayer = players.getActivePlayer();
        activePlayer.confirmSelection();
    }

    /**
     * Permet de passer son tour si et seulement si le joueur actif a déjà pioché un chromino.
     * */
    public void pass() {
        if(havePickedChromino) {
            players.onPass();
            havePickedChromino = false;
        }
    }

    /**
     * Méthode à appeler pour détecter la fin d'un tour et remettre les compteurs liés au tour à zéro.
     * */
    public void tryToClearRound() {
        players.tryToClearRound();
    }
}
