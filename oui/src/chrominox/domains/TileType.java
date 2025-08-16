package chrominox.domains;

import java.util.Objects;

/**
 * Un type de tuile représente la couleur que peut contenir une tuile.
 */
public enum TileType {
	CAMELEON, CYAN, GREEN, MAGENTA, RED, YELLOW;

    /**
     * Retourne vrai si une des tuiles est de type caméléon ou si les deux tuiles sont de meme couleur.
     *
     * @throws NullPointerException si that vaut {@code null}.
     * */
    public boolean isCompatibleWith(TileType that) {
        Objects.requireNonNull(that, "argument must not be null");
        return this == CAMELEON || that == CAMELEON || this == that;
    }
}
