package chrominox.domains;

import java.util.*;

/**
 * Une mosaique associe des types de tuiles et des valeurs à des positions.
 * <p>
 * Une mosaïque est itérable sur les positions occupées par des tuiles. L'itérateur retourné est protégé contre les
 * modifications externes.
 *</p>
 * @see {@link Position2D}
 * @see {@link TileType}
 */
public final class ChroMosaic implements Iterable<Position2D> {
	public static final Coordinate FIRST_COORDINATE = new Coordinate(new Position2D(-1, 0), new Position2D(0, 0), new Position2D(1, 0));
	private static final int NB_CONTACT = 2;

	private final Map<Position2D, Chromino> positionsToChrominoes;
	private final Map<Position2D, TileType> positionsToTile;

	/**
	 * Construit une mosaïque à partir d'un premier chormino.
	 *
	 * @param firstChromino le chromino placé au centre. Il occupera les points @{code (-1,0), (0,0) et (1,0)}.</p>
	 * @throws NullPointerException si firstChromino vaut null
	 */
	public ChroMosaic(Chromino firstChromino) {
		Objects.requireNonNull(firstChromino, "firstChromino must not be null");

		positionsToChrominoes = new HashMap<>();
		for(var pos : FIRST_COORDINATE) {
			positionsToChrominoes.put(pos, firstChromino);
		}

		positionsToTile = new HashMap<>();
		addToUsedPoints(firstChromino, FIRST_COORDINATE);
	}

	/**
	 * Retourne la tuile associée à la position ou null si la tuile n'existe pas.
	 * 
	 * @throws NullPointerException si l'argument vaut null.
	 * */
	public TileType getTileAt(Position2D position2D) {
		Objects.requireNonNull(position2D, "argument must no be null");
		return positionsToTile.get(position2D);
	}

	@Override
	public Iterator<Position2D> iterator() {
		return Set.copyOf(positionsToTile.keySet()).iterator();
	}

	/**
	 * Calcule le nombre de points à ajouter au joueur.
	 * 
	 * @param chromino le chromino posé dont on souhaite connaitre les points.
	 * @param coordinate les coordonnées où le chromino a été posé.
	 */
	public int computePointsFor(final Chromino chromino, final Coordinate coordinate) {
		var positionInContacts = findContactsFor(coordinate);
		int total = chromino.getPoints();

		for (final Position2D positionInContact : positionInContacts) {
			var matchedChromino = getChrominoAt(positionInContact);

			if(!chromino.equals(matchedChromino)) {
				total += matchedChromino.getPoints();
			}
		}

		return total;
	}

	private Chromino getChrominoAt(Position2D position) {
		return positionsToChrominoes.get(position);
	}

	/**
	 * Ajoute le {@code Chromino} à la coordonnée {@code Coordinate}
	 * 
	 * @return ActionResult.SUCCESS si le chromino a été ajouté, sinon un code expliquant l'erreur
	 * @throws NullPointerException si chromino ou coordinate valent null
	 */
	public ActionResult put(final Chromino chromino, final Coordinate coordinate) {
		Objects.requireNonNull(chromino, "chromino must not be null");
		Objects.requireNonNull(coordinate, "coordinate must not be null");
		
		if (!checkSuperposition(coordinate)) {
			return ActionResult.ON_OTHER_CHROMINO;
		}

		// Vérifie s'il y a au moins deux tuiles qui se touchent
		var contactPositions = findContactsFor(coordinate);

		if (contactPositions.size() < NB_CONTACT) {
			return ActionResult.AT_LEAST_TWO;
		}

		var tile = checkTileType(chromino, coordinate, contactPositions);

		if (tile.equals(ActionResult.SUCCESS)) {
			for(var position : coordinate) {
				positionsToChrominoes.put(position, chromino);	
			}

			addToUsedPoints(chromino, coordinate);
		}

		return tile;
	}

	private boolean checkSuperposition(final Coordinate coordinate) {
		for (final Position2D position2D : coordinate) {
			if (positionsToTile.containsKey(position2D)) { // 1 opération
				return false;
			}
		}
		return true;
	}

	private Set<Position2D> findContactsFor(Coordinate coordinate) {
		var contacts = new HashSet<Position2D>();
		for (final Position2D position : coordinate) {
			for(var neighbor : position.getNeighbors()) {
				if(positionsToTile.containsKey(neighbor)) {
					contacts.add(neighbor);
				}
			}
		}
		return contacts;
	}

	private ActionResult checkTileType(final Chromino chromino, final Coordinate coordinate,
									   final Set<Position2D> contactPoints) {
		for (final Position2D toAdd : coordinate) {
			var positionsInContact = new HashSet<>(toAdd.getNeighbors());
			positionsInContact.retainAll(contactPoints);

			for (final Position2D position : positionsInContact) {
				var tileInContact = positionsToTile.get(position);
				var tileToAdd = chromino.getTileAt(coordinate.indexOf(toAdd));

				if (!tileInContact.isCompatibleWith(tileToAdd)) {
					return ActionResult.ONE_TILE_WRONG;
				}
			}
		}

		return ActionResult.SUCCESS;
	}

	private void addToUsedPoints(final Chromino chromino, final Coordinate coordinate) {
		int i = 0;
		for (final Position2D position2D : coordinate) {
			positionsToTile.put(position2D, chromino.getTileAt(i));
			i++;
		}
	}

}
