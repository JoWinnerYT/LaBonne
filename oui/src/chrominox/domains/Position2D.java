package chrominox.domains;

import java.util.*;

/**
 * Représente une position dans un espace à 2 dimensions par une valeur en x et une valeur en y.
 * <p>Les objets de cette classe sont immuables.</p>
 */
public final class Position2D {
	private static final int NEIGHBOR_DISTANCE = 1;

	public static Position2D UNKNOWN = new Position2D(Integer.MIN_VALUE, Integer.MIN_VALUE);

	/**
	 * Coordonnée {@code x} du point
	 */
	private final int x;
	/**
	 * Coordonnée {@code y} du point
	 */
	private final int y;

	/**
	 * Initialise le point avec ses coordonnées {@code x} et {@code y}.
	 * 
	 * @param x
	 * @param y
	 */
	public Position2D(final int x, final int y) {
		this.x = x;
		this.y = y;
	}

	@Override
	public int hashCode() {
		return Objects.hash(x, y);
	}

	@Override
	public boolean equals(final Object obj) {
		if (this == obj) {
			return true;
		}

		if (!(obj instanceof final Position2D that)) {
			return false;
		}

		return x == that.x && y == that.y;
	}

	@Override
	public String toString() {
		return String.format("(%d;%d)", x, y);
	}

	public int getX() {
		return this.x;
	}

	public int getY() {
		return this.y;
	}

	/**
	 * Permet de vérifier si un point est à côté d'un autre point.
	 * 
	 * @param other un autre point
	 * @return {@code true} si les deux points sont côte-à-côte
	 */
	public boolean isNextTo(final Position2D other) {
		return Math.abs(getX() - other.getX()) + Math.abs(getY() + other.getY()) == 1;
	}

	/**
	 * Permet de déplacer le point sur un écran graphique. Les opérations sur le
	 * {@code x} affecte donc les colonnes, tandis que les opérations sur le
	 * {@code y} affecte les lignes.
	 * 
	 * @param dx nombre de lignes à déplacer
	 * @param dy nombre de colonnes à déplacer
	 */
	public Position2D move(final int dx, final int dy) {
		return new Position2D(x + dx, y + dy);
	}

	/**
	 * Permet de faire tourner un point autour d'un autre dans le sens anti-horloger
	 * et de 90°.
	 * 
	 * @param center point autour du quel tourner
	 */
	public Position2D turnAround(final Position2D center) {
		int newX = center.getX() - getX();
		int newY = center.getY() - getY();
		final int temp = newX;

		newX = -newY;
		newY = temp;

		return new Position2D(center.getX() + newX, center.getY() + newY);
	}

	/**
	 * Filtre les points en contact avec ce point selon les règles de la distance Manhattan.
	 * 
	 * @param others les points à filtrer
	 * @return le nombre de points en contact
	 */
	public List<Position2D> contactWith(Collection<Position2D> others) {
		List<Position2D> neighbors = new ArrayList<>();

		for (var point : others) {
			var distance = Math.abs(this.x - point.x) + Math.abs(this.y - point.y);
			if(distance == NEIGHBOR_DISTANCE) {
				neighbors.add(point);
			}
		}

		return neighbors;
	}

	/**
	 * Retourne les positions voisines de cette position.
	 * <p>
	 * Les positions voisines sont de distances de Manhattan égales à 1.
	 * </p>
	 * */
    public Collection<Position2D> getNeighbors() {
		return List.of(
				this.move(-1,0),
				this.move(0,-1),
				this.move(1,0),
				this.move(0,1)
		);
    }
}
