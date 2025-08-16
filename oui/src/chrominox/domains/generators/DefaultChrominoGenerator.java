package chrominox.domains.generators;

import chrominox.domains.*;

import java.util.*;

/**
 * Génère des listes de 80 chrominos, dont 5 caméléon, dans un ordre aléatoire.
 * 
 * */
public class DefaultChrominoGenerator implements ChrominoGenerator {

    public static final TileType[] COLORS = Arrays.copyOfRange(TileType.values(), 1, TileType.values().length);
    public static final int CAMELEONS_SIZE = 5;

    @Override
    public List<Chromino> generateChrominoes() {
        final List<Chromino> results = new ArrayList<>(80);

        for (int i = 0; i < COLORS.length; i++) {
            for (int j = i; j < COLORS.length; j++) {
                for (TileType current : COLORS) {
                    results.add(new Chromino(COLORS[i], current, COLORS[j]));
                }
            }
        }

        results.addAll(generateCameleon());
        Collections.shuffle(results);

        return results;
    }

    /**
     * Permet de générer une liste de caméléons différents.
     *
     * @return une liste de caméléon
     */
    private List<Chromino> generateCameleon() {
        var temp = new HashSet<Chromino>();
        var results = new ArrayList<Chromino>(CAMELEONS_SIZE);

        for (TileType color1 : COLORS) {
            for (TileType color2 : COLORS) {
                if (color1 != color2) {
                    temp.add(new Chromino(color1, TileType.CAMELEON, color2));
                }
            }
        }

        int count = 0;
        var cameleonIterator = temp.iterator();
        while (count < CAMELEONS_SIZE) {
            results.add(cameleonIterator.next());
            count++;
        }

        return results;
    }
}
