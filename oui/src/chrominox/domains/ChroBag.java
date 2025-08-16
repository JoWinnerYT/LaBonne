package chrominox.domains;

import java.util.*;

/**
 * Représente un sac de chromino.
 * <p>
 *     Le sac tire ses chrominos d'un générateur qui assure l'ordre de récupération des chrominos.
 * </p>
 */
public final class ChroBag implements Bag {
	private final Queue<Chromino> chrominoes;

	/**
	 * Construit un sac à partir d'une collection de chrominos définie.
	 *
	 * @throws NullPointerException si {@code source} n'est pas défini
	 * */
	public ChroBag(Collection<Chromino> source) {
		Objects.requireNonNull(source, "source indéfinie");

		this.chrominoes = new LinkedList<>(source);
	}

	@Override
	public int size() {
		return chrominoes.size();
	}

	@Override
	public boolean isEmpty() {
		return chrominoes.isEmpty();
	}

	@Override
	public Chromino takeNext() {
		var chrominoesTaken = takeNext(1);
		return chrominoesTaken.getFirst();
	}

	@Override
	public List<Chromino> takeNext(final int count) {
		Objects.checkIndex(count - 1, chrominoes.size());

		final List<Chromino> list = new ArrayList<>(count);
		for (int i = 0; i < count; i++) {
			list.add(chrominoes.poll());
		}

		return list;
	}

	 @Override
	public Chromino takeCameleon() {
		for (final Chromino chromino : chrominoes) {
			if (chromino.isCameleon()) {
				chrominoes.remove(chromino);
				return chromino;
			}
		}

		throw new NoSuchElementException("Aucun caméléon a été trouvé.");
	}

}
