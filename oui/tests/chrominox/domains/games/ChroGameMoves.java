package chrominox.domains.games;

import chrominox.domains.ActionResult;

/**
 * Cette classe reprend les actions de jeu décrites dans les énoncés.
 * <p>
 *     Chaque action correspond à une méthode statique à appeler dans les tests unitaires
 *     validant les parties de jeu.
 * </p>
 * */
class ChroGameMoves {
    static ActionResult playTA_4_1(AbstractChroGame game) {
        game.selectNext();
        game.confirmSelection();

        game.rotate();
        game.move(-1, -2);

        return game.addSelectionToMosaic();
    }

    static ActionResult playTA_4_2(AbstractChroGame game) {
        game.selectNext();
        game.selectNext();
        game.confirmSelection();

        game.move(-1, -1);

        return game.addSelectionToMosaic();
    }

    static ActionResult playTA_4_4(AbstractChroGame game) {
        game.selectNext();
        game.selectNext();
        game.selectNext();
        game.confirmSelection();

        game.rotate();
        game.rotate();
        game.move(1, 1);

        return game.addSelectionToMosaic();
    }

    static ActionResult playTA_4_5(AbstractChroGame game) {
        game.confirmSelection();

        game.rotate();
        game.rotate();
        game.move(1, 2);

        return game.addSelectionToMosaic();
    }

    static ActionResult playTA_4_6(AbstractChroGame game) {
        game.selectNext();
        game.selectNext();
        game.selectNext();
        game.confirmSelection();

        game.rotate();
        game.move(3, 1);

        return game.addSelectionToMosaic();
    }

    static ActionResult playTA_5_3(AbstractChroGame game) {
        game.pickChromino();

        game.rotate();
        game.move(-2, 1);

        return game.addSelectionToMosaic();
    }

    static void playTA_5_4(AbstractChroGame game) {
        game.pickChromino();
        game.pass();
    }

    static ActionResult playTA_7_before(AbstractChroGame game) {
        //P1 first move
        game.selectNext();
        game.selectNext();
        game.confirmSelection();

        game.rotate();
        game.move(4,0);

        game.addSelectionToMosaic();

        //P2 first move
        game.selectNext();
        game.confirmSelection();
        game.rotate();
        game.move(5,1);

        game.addSelectionToMosaic();
        game.tryToClearRound();

        //P1 second move
        game.confirmSelection();
        game.rotate();
        game.rotate();
        game.move(0,3);

        game.addSelectionToMosaic();

        //P2 second move
        game.confirmSelection();
        game.rotate();
        game.rotate();
        game.move(-1, 4);

        game.addSelectionToMosaic();
        game.tryToClearRound();

        //P1 third move
        game.confirmSelection();
        game.rotate();
        game.rotate();
        game.move(0,5);

        return game.addSelectionToMosaic();
    }

    static void playTA_7_2(AbstractChroGame game) {
        game.pickChromino();
        game.pass();
    }

    static ActionResult playTA_7_3(AbstractChroGame game) {
        game.selectNext();
        game.confirmSelection();

        game.move(4,3);

        return game.addSelectionToMosaic();
    }
}
