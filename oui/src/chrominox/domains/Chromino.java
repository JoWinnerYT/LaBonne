package chrominox.domains;

import java.util.*;

/**
 * Représente un chromino sous la forme d'un objet valeur.
 * <p>
 *     Un chromino est un assemblage de trois tuiles.
 * </p>
 */
public final class Chromino {

	/*
	 * Représente les tuiles du chromino.
	 *
	 * Si le chromino est orienté vers l'ouest, tiles[0] correspond à la couleur de la première tuiles.
	 *
	 */
	private final List<TileType> tiles;

	/**
	 * Construit le chromino {@code [tile1, tile2, tile3]}.
	 * 
	 * @param tile1 le type de la première tuile, non-null
	 * @param tile2 le type de la seconde tuile, non-null
	 * @param tile3 le type de troisième tuile, non-null
	 * @throws IllegalArgumentException si un des arguments vaut {@code null}.
	 */
	public Chromino(final TileType tile1, final TileType tile2, final TileType tile3) {
		if (tile1 == null || tile2 == null || tile3 == null) {
			throw new IllegalArgumentException("Une des couleurs est nulle.");
		}

		tiles = List.of(tile1, tile2, tile3);
	}

	@Override
	public String toString() {
		return String.format("[%s,%s,%s]", tiles.get(0), tiles.get(1), tiles.get(2));
	}

	@Override
	public int hashCode() {
		int hash = 0;
		for (TileType tile : tiles) {
			hash += tile.hashCode();
		}

		return hash;
	}

	@Override
	public boolean equals(final Object other) {
		return this == other || 
				(other instanceof Chromino that && 
						equals(that.getTileAt(0), that.getTileAt(1), that.getTileAt(2)));
	}

	/**
	 * Surcharge de l'égalité pour obtenir {@code true} en cas de chromino en miroir.
	 * 
	 * @param tile1 couleur 1
	 * @param tile2 couleur 2
	 * @param tile3 couleur 3
	 * @return {@code true} si le chromino possède les mêmes couleurs ou des
	 *         couleurs en miroir. <br>
	 *         Exemple: RED - GREEN - BLUE == BLUE - GREEN - RED
	 */
	private boolean equals(final TileType tile1, final TileType tile2, final TileType tile3) {
		if (this.getTileAt(1) != tile2) {
			return false;
		}

		return (this.getTileAt(0) == tile1 && this.getTileAt(2) == tile3)
				|| (this.getTileAt(0) == tile3 && this.getTileAt(2) == tile1);
	}

	/**
	 * Déterminer si ce chromino est un caméléon valide.
	 * <p>Un chromino caméléon a sa tuile centrale de type caméléon et deux tuiles extérieures différentes</p>
	 */
	public boolean isCameleon() {
		return tiles.indexOf(TileType.CAMELEON) == 1
				&& tiles.lastIndexOf(TileType.CAMELEON) == 1
				&& getTileAt(0) != getTileAt(2);
	}

	/**
	 * Permet de déterminer si toutes les couleurs du chromino sont différentes.
	 * 
	 * @return {@code true} si toutes les pièces sont différentes
	 */
	public boolean hasDifferentTiles() {
		for (int i = 0; i < tiles.size(); i++) {
			for (int j = i + 1; j < tiles.size(); j++) {
				if (getTileAt(i).equals(getTileAt(j))) {
					return false;
				}
			}
		}

		return true;
	}

	/**
	 * Permet d'obtenir une couleur à la position {@code i}.
	 * 
	 * @param position position de la tuiles
	 * @return la couleur de la tuile à la position donnée
	 */
	public TileType getTileAt(final int position) {
		Objects.checkIndex(position, tiles.size());

		return tiles.get(position);
	}

	/**
	 * Permet d'obtenir la couleur à la position {@code i} du chromino.
	 * 
	 * @param position la position de la couleur sur le chromino
	 * @return la couleur à la position {@code i} du chromino
	 */
	public String getColorAt(final int position) {
		Objects.checkIndex(position, tiles.size());
		return getTileAt(position).toString();
	}
	
	/**
	 * Calcule la valeur d'un chromino.
	 * <p>
	 * Cette valeur correspond au nombre de couleurs différentes de ses tuiles.
	 * </p>
	 * @return la valeur du chromino
	 */
	public int getPoints() {
		return Set.copyOf(tiles).size();
	}

}
