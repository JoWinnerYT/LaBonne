package chrominox.domains;

import java.util.*;

/**
 * Spécifie le comportement d'un sac de chrominos.
 */
public interface Bag {
	
	/**
	 * Retourne la taille de ce sac.
	 * <p>
	 *     La taille correspond au nombre de chrominoes que ce sac contient.
	 * </p>
	 */
	int size();

	/**
	 * @return {@code true} si ce sac est vide.
	 *<p>
	 *     La condition suivante doit tenir : {@code si this.isEmpty() alors this.size()==0}
	 *</p>
	 */
	boolean isEmpty();

	/**
	 * Pioche un chromino aléatoirement dans le sac.
	 *
	 */
	Chromino takeNext();
	
	/**
	 * Pioche les {@code count} chrominos suivants.
	 * 
	 * @param count le nombre de chromino à piocher, l'argument doit être positif
	 * @return une liste de {@code count} chrominos
	 * @throws IndexOutOfBoundsException si {@code count <= 0} ou {@code count >= size()}
	 */
	List<Chromino> takeNext(int count);
	
	/**
	 * Tire le chromino caméléon suivant
	 * 
	 * @return un chromino caméléon, sinon {@code null}
	 * @throws NoSuchElementException si ce sac ne possède plus de chromino caméléon.
	 */
	Chromino takeCameleon();

}
