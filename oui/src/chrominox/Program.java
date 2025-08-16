/**
 * Contient tout le code de l'application chrominox.
 */
package chrominox;

import java.util.List;


import chrominox.domains.generators.DefaultChrominoGenerator;
import chrominox.swing.*;
import chrominox.domains.games.DefaultChroGameFactory;
import chrominox.supervisors.*;
import chrominox.supervisors.commons.ViewId;

/**
 * Construit l'application et lance son exécution.
 * 
 * @author Nicolas Hendrikx
 */
public final class Program {

	/**
	 * Point d'entrée d'une exécution.
	 * L'application ne tient pas compte des arguments.
	 * 
	 * @param args une liste d'arguments. 
	 */
	public static void main(String[] args) {
		final DefaultChroGameFactory factory = new DefaultChroGameFactory(new DefaultChrominoGenerator());
		final MainWindow window = new MainWindow("Ai 2025 - chrominox - Hendrikx Nicolas", List.of(
			new SwingMainMenuView(new MainMenuSupervisor(factory)),
			new SwingPlayGameView(new PlayGameSupervisor(factory)),
			new SwingGameOverView(new GameOverSupervisor(factory)))
		);
		window.start(ViewId.MAIN_MENU);
	}

}
