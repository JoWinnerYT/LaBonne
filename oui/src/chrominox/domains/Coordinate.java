package chrominox.domains;

import java.util.*;

/**
 * Représente les coordonnées d'un chromino.
 * <p>
 *     Les coordonnées d'un chromino correspondent à une séquence de trois points.
 *     Le point i désigne la position de la tuile i, pour i allant de 0 à 2.
 * </p>
 * <p>
 *     Les objets de cette classe sont immuables.
 * </p>
 */
public final class Coordinate implements Iterable<Position2D> {
	public static final Coordinate UNKNOWN = new Coordinate(
			Position2D.UNKNOWN,
			Position2D.UNKNOWN,
			Position2D.UNKNOWN);
	/**
	 * Points des couleurs formant la coordonnée.
	 */
	private final List<Position2D> coordinates;

	/**
	 * Instancie une coordonnée.
	 * 
	 * @param position2DS les points formants la coordonnée
	 */
	public Coordinate(final Position2D... position2DS) {
		this.coordinates = List.of(position2DS);
	}

	/**
	 * Méthode de fabrique statique qui crée une coordonnée horizontale dont la position centrale est reçue en argument.
	 *
	 * @return la coordonnée (center - (1,0), center, center + (1,0))
	 * */
    public static Coordinate ofCenter(Position2D center) {
		Objects.requireNonNull(center);
		return new Coordinate(center.move(-1,0), center, center.move(1,0));
    }

	/**
	 * Méthode de fabrique statique qui crée une coordonnée verticale dont la position centrale est reçue en argument.
	 *
	 * @return la coordonnée (center - (0,1), center, center + (0,1))
	 * */
	public static Coordinate ofCenterVertical(Position2D center) {
		Objects.requireNonNull(center);
		return new Coordinate(center.move(0,-1), center, center.move(0,1));
	}

	@Override
	public int hashCode() {
		return Objects.hash(coordinates);
	}

	@Override
	public boolean equals(final Object other) {
		return this==other || 
				(other instanceof Coordinate that && 
						Objects.equals(coordinates, that.coordinates));
	}

	@Override
	public String toString() {
		return coordinates.toString();
	}

	/**
	 * Permet de vérifier si une coordonnée rentre en collision avec une autre
	 * coordonnée.
	 * 
	 * @param other l'autre coordonnée
	 * @return {@code true} si la coordonnée rentre en collision avec {@code other},
	 *         sinon faux
	 */
	public boolean collideWith(final Coordinate other) {
		for (final Position2D position2D2D : coordinates) {
			if (other.coordinates.contains(position2D2D)) {
				return true;
			}
		}
		return false;
	}

	/**
	 * Deplace tous les points selon le vecteur (dx, dy)
	 * 
	 * @param dx décalage pour le composant x
	 * @param dy décalage pour le composant y
	 */
	public Coordinate move(final int dx, final int dy) {
		return new Coordinate(
				getPositionAt(0).move(dx, dy),
				getPositionAt(1).move(dx, dy),
				getPositionAt(2).move(dx, dy)
		);
	}

	/**
	 * Effectue une rotation de 90°, dans le sens anti-horaire
	 */
	public Coordinate rotate() {
		var center = getPositionAt(1);
		return new Coordinate(
				getPositionAt(0).turnAround(center),
				center,
				getPositionAt(2).turnAround(center)
		);
	}

	/**
	 * Retourne l'indice du point reçu en argument ou -1 si ce point n'appartient pas à la coordonnée.
	 *
	 * @return 0,1 ou 2 si l'argument appartient à la coordonnée ou -1.
	 */
	public int indexOf(Position2D position2D) {
		int position = 0;
		for (var coordintate : coordinates) {
			if (coordintate.equals(position2D)) {
				return position;
			}
			position++;
		}
		return -1;
	}
	
	/**
	 * Vérifie si une coordonnée possède un point.
	 * 
	 * @param lost le point à vérifier
	 * @return {@code true} si le point appartient à la coordonnée
	 */
	public boolean contains(Position2D lost) {
		return coordinates.contains(lost);
	}

	/**
	 * Retourne la position correspondant à l'indice.
	 * 
	 * @throws IndexOutOfBoundsException si i est en dehors de l'intervale.
	 * */
	public Position2D getPositionAt(int index) {
		Objects.checkIndex(index, coordinates.size());
		return coordinates.get(index);
	}

	@Override
	public Iterator<Position2D> iterator() {
		return coordinates.iterator();
	}
}
