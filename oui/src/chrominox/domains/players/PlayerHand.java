package chrominox.domains.players;

import chrominox.domains.*;

import java.util.*;

/**
 * Représente la main d'un joueur contenant des chrominos
 */
public final class PlayerHand implements Iterable<Chromino> {

	private final List<Chromino> chrominoes;
	private int activeIndex;

	/**
	 * Initialise une main vide.
	 */
	public PlayerHand() {
		this(List.of());
	}

	/**
	 * Initialise la main avec une collection de chrominos.
	 * 
	 * @param chrominoes les chrominos à placer en main
	 */
	public PlayerHand(final Collection<Chromino> chrominoes) {
		Objects.requireNonNull(chrominoes);

		this.chrominoes = new ArrayList<>(List.copyOf(chrominoes));
		this.activeIndex = 0;
	}

	/**
	 * Récupère le nombre de chromino en main.
	 * 
	 * @return le nombre de chromino en main
	 */
	public int size() {
		return chrominoes.size();
	}

	/**
	 * Permet de passer au chromino suivant.
	 */
	public void selectNext() {
		activeIndex = (activeIndex + 1) % size();
	}

	/**
	 * Permet de récupérer le chromino actuel.
	 * 
	 * @return le chromino actuel
	 * @throws IndexOutOfBoundsException si la liste est vide
	 */
	public Chromino getSelected() {
		return get(activeIndex);
	}

	/**
	 * Permte d'obtenir le {@code n}<sup>{@code ième}</sup> chromino de la main.
	 * 
	 * @param pos position du chromino dans la main
	 * @return le chromino à la position {@code pos}
	 * @throws IndexOutOfBoundsException si l'index passé est hors de la main
	 */
	public Chromino get(final int pos) {
		Objects.checkIndex(pos, size());

		return chrominoes.get(pos);
	}

	/**
	 * Permet d'ajouter un chromino à la main.
	 * 
	 * @param toAdd le chromino à ajouter
	 * @return {@code true} si le chromino a été ajouté, sinon {@code false}
	 */
	public boolean add(final Chromino toAdd) {
		Objects.requireNonNull(toAdd);
		activeIndex = chrominoes.size();
		return chrominoes.add(toAdd);
	}

	/**
	 * Retire le chromino sélectionné de cette main et revient au premier chromino en main.
	 *<p>
	 *     Ne fais rien si la main est vide.
	 *</p>
	 */
	public void removeSelected() {
		if(chrominoes.isEmpty()) {
			return;
		}

		Objects.checkIndex(activeIndex, size());
		chrominoes.remove(activeIndex);
		activeIndex = 0;
	}

	@Override
	public Iterator<Chromino> iterator() {
		return List.copyOf(chrominoes).iterator();
	}
}
