package chrominox.domains.generators;

import chrominox.domains.*;

import java.util.Collection;
import java.util.List;

public class FakeChrominoGenerator implements ChrominoGenerator {
    public final static ChrominoGenerator DEFAULT = new FakeChrominoGenerator();
    public static final Collection<Chromino> ELEVEN_SAMPLE = List.of(
            new Chromino(TileType.CYAN, TileType.CAMELEON, TileType.RED),
            new Chromino(TileType.MAGENTA, TileType.CAMELEON, TileType.RED),
            new Chromino(TileType.RED, TileType.RED, TileType.YELLOW),
            new Chromino(TileType.CYAN, TileType.CYAN, TileType.CYAN),
            new Chromino(TileType.MAGENTA, TileType.RED, TileType.YELLOW),
            new Chromino(TileType.MAGENTA, TileType.GREEN, TileType.GREEN),
            new Chromino(TileType.YELLOW, TileType.CAMELEON, TileType.GREEN),
            new Chromino(TileType.RED, TileType.YELLOW, TileType.YELLOW),
            new Chromino(TileType.YELLOW, TileType.YELLOW, TileType.YELLOW),
            new Chromino(TileType.MAGENTA, TileType.RED, TileType.RED),
            new Chromino(TileType.MAGENTA, TileType.MAGENTA, TileType.GREEN));

    public static final Collection<Chromino> TWENTY_ONE_SAMPLE = List.of(
            new Chromino(TileType.CYAN, TileType.CAMELEON, TileType.RED),
            new Chromino(TileType.MAGENTA, TileType.CAMELEON, TileType.RED),
            new Chromino(TileType.RED, TileType.RED, TileType.YELLOW),
            new Chromino(TileType.CYAN, TileType.CYAN, TileType.CYAN),
            new Chromino(TileType.MAGENTA, TileType.RED, TileType.YELLOW),
            new Chromino(TileType.MAGENTA, TileType.GREEN, TileType.GREEN),
            new Chromino(TileType.YELLOW, TileType.CAMELEON, TileType.GREEN),
            new Chromino(TileType.RED, TileType.YELLOW, TileType.YELLOW),
            new Chromino(TileType.YELLOW, TileType.YELLOW, TileType.YELLOW),
            new Chromino(TileType.MAGENTA, TileType.RED, TileType.RED),
            new Chromino(TileType.MAGENTA, TileType.MAGENTA, TileType.GREEN),
            new Chromino(TileType.CYAN, TileType.RED, TileType.CYAN),
            new Chromino(TileType.MAGENTA, TileType.GREEN, TileType.YELLOW),
            new Chromino(TileType.RED, TileType.RED, TileType.RED),
            new Chromino(TileType.CYAN, TileType.CAMELEON, TileType.GREEN),
            new Chromino(TileType.YELLOW, TileType.CAMELEON, TileType.MAGENTA),
            new Chromino(TileType.CYAN, TileType.GREEN, TileType.MAGENTA),
            new Chromino(TileType.CYAN, TileType.MAGENTA, TileType.RED),
            new Chromino(TileType.CYAN, TileType.RED, TileType.YELLOW),
            new Chromino(TileType.CYAN, TileType.GREEN, TileType.RED),
            new Chromino(TileType.CYAN, TileType.GREEN, TileType.YELLOW)
    );

    private int callsCount = 0;

    @Override
    public List<Chromino> generateChrominoes() {
        ++callsCount;
        return List.of(
            new Chromino(TileType.CYAN, TileType.CAMELEON, TileType.RED),
            new Chromino(TileType.MAGENTA, TileType.CAMELEON, TileType.RED),
            new Chromino(TileType.RED, TileType.RED, TileType.YELLOW),
            new Chromino(TileType.CYAN, TileType.CYAN, TileType.CYAN),
            new Chromino(TileType.MAGENTA, TileType.RED, TileType.YELLOW),
            new Chromino(TileType.MAGENTA, TileType.GREEN, TileType.GREEN),
            new Chromino(TileType.YELLOW, TileType.CAMELEON, TileType.GREEN),
            new Chromino(TileType.RED, TileType.YELLOW, TileType.YELLOW),
            new Chromino(TileType.YELLOW, TileType.YELLOW, TileType.YELLOW),
            new Chromino(TileType.MAGENTA, TileType.RED, TileType.RED),
            new Chromino(TileType.MAGENTA, TileType.MAGENTA, TileType.GREEN),
            new Chromino(TileType.CYAN, TileType.RED, TileType.CYAN),
            new Chromino(TileType.MAGENTA, TileType.GREEN, TileType.YELLOW),
            new Chromino(TileType.RED, TileType.RED, TileType.RED),
            new Chromino(TileType.CYAN, TileType.CAMELEON, TileType.GREEN),
            new Chromino(TileType.YELLOW, TileType.CAMELEON, TileType.MAGENTA),
            new Chromino(TileType.CYAN, TileType.GREEN, TileType.MAGENTA),
            new Chromino(TileType.CYAN, TileType.MAGENTA, TileType.RED),
            new Chromino(TileType.CYAN, TileType.RED, TileType.YELLOW),
            new Chromino(TileType.CYAN, TileType.GREEN, TileType.RED),
            new Chromino(TileType.CYAN, TileType.GREEN, TileType.YELLOW),
            new Chromino(TileType.CYAN, TileType.MAGENTA, TileType.YELLOW),
            new Chromino(TileType.GREEN, TileType.MAGENTA, TileType.RED),
            new Chromino(TileType.GREEN, TileType.RED, TileType.YELLOW),
            new Chromino(TileType.GREEN, TileType.YELLOW, TileType.CYAN),
            new Chromino(TileType.GREEN, TileType.MAGENTA, TileType.YELLOW),
            new Chromino(TileType.GREEN, TileType.MAGENTA, TileType.CYAN),
            new Chromino(TileType.GREEN, TileType.RED, TileType.CYAN),
            new Chromino(TileType.MAGENTA, TileType.YELLOW, TileType.CYAN),
            new Chromino(TileType.MAGENTA, TileType.CYAN, TileType.GREEN),
            new Chromino(TileType.MAGENTA, TileType.RED, TileType.CYAN),
            new Chromino(TileType.MAGENTA, TileType.RED, TileType.GREEN),
            new Chromino(TileType.MAGENTA, TileType.YELLOW, TileType.GREEN),
            new Chromino(TileType.RED, TileType.YELLOW, TileType.CYAN),
            new Chromino(TileType.RED, TileType.CYAN, TileType.GREEN),
            new Chromino(TileType.RED, TileType.GREEN, TileType.MAGENTA),
            new Chromino(TileType.RED, TileType.YELLOW, TileType.GREEN),
            new Chromino(TileType.RED, TileType.YELLOW, TileType.MAGENTA),
            new Chromino(TileType.RED, TileType.CYAN, TileType.MAGENTA),
            new Chromino(TileType.YELLOW, TileType.CYAN, TileType.GREEN),
            new Chromino(TileType.YELLOW, TileType.MAGENTA, TileType.RED),
            new Chromino(TileType.YELLOW, TileType.CYAN, TileType.MAGENTA),
            new Chromino(TileType.YELLOW, TileType.CYAN, TileType.RED),
            new Chromino(TileType.YELLOW, TileType.GREEN, TileType.RED),
            new Chromino(TileType.CYAN, TileType.GREEN, TileType.CYAN),
            new Chromino(TileType.CYAN, TileType.CYAN, TileType.GREEN),
            new Chromino(TileType.CYAN, TileType.MAGENTA, TileType.CYAN),
            new Chromino(TileType.CYAN, TileType.CYAN, TileType.MAGENTA),
            new Chromino(TileType.CYAN, TileType.CYAN, TileType.RED),
            new Chromino(TileType.CYAN, TileType.YELLOW, TileType.CYAN),
            new Chromino(TileType.CYAN, TileType.CYAN, TileType.YELLOW),
            new Chromino(TileType.GREEN, TileType.CYAN, TileType.GREEN),
            new Chromino(TileType.GREEN, TileType.GREEN, TileType.CYAN),
            new Chromino(TileType.GREEN, TileType.MAGENTA, TileType.GREEN),
            new Chromino(TileType.GREEN, TileType.RED, TileType.GREEN),
            new Chromino(TileType.GREEN, TileType.GREEN, TileType.RED),
            new Chromino(TileType.GREEN, TileType.YELLOW, TileType.GREEN),
            new Chromino(TileType.GREEN, TileType.GREEN, TileType.YELLOW),
            new Chromino(TileType.GREEN, TileType.GREEN, TileType.GREEN),
            new Chromino(TileType.MAGENTA, TileType.CYAN, TileType.MAGENTA),
            new Chromino(TileType.MAGENTA, TileType.MAGENTA, TileType.CYAN),
            new Chromino(TileType.MAGENTA, TileType.GREEN, TileType.MAGENTA),
            new Chromino(TileType.MAGENTA, TileType.RED, TileType.MAGENTA),
            new Chromino(TileType.MAGENTA, TileType.MAGENTA, TileType.RED),
            new Chromino(TileType.MAGENTA, TileType.YELLOW, TileType.MAGENTA),
            new Chromino(TileType.MAGENTA, TileType.MAGENTA, TileType.YELLOW),
            new Chromino(TileType.MAGENTA, TileType.MAGENTA, TileType.MAGENTA),
            new Chromino(TileType.RED, TileType.CYAN, TileType.RED),
            new Chromino(TileType.RED, TileType.RED, TileType.CYAN),
            new Chromino(TileType.RED, TileType.GREEN, TileType.RED),
            new Chromino(TileType.RED, TileType.RED, TileType.GREEN),
            new Chromino(TileType.RED, TileType.MAGENTA, TileType.RED),
            new Chromino(TileType.RED, TileType.YELLOW, TileType.RED),
            new Chromino(TileType.YELLOW, TileType.CYAN, TileType.YELLOW),
            new Chromino(TileType.YELLOW, TileType.YELLOW, TileType.CYAN),
            new Chromino(TileType.YELLOW, TileType.GREEN, TileType.YELLOW),
            new Chromino(TileType.YELLOW, TileType.YELLOW, TileType.GREEN),
            new Chromino(TileType.YELLOW, TileType.MAGENTA, TileType.YELLOW),
            new Chromino(TileType.YELLOW, TileType.YELLOW, TileType.MAGENTA),
            new Chromino(TileType.YELLOW, TileType.RED, TileType.YELLOW)
        );
    }

    public boolean haveBeenCalledOneTime() {
        return callsCount == 1;
    }

    public boolean hasNotBeenCalled() {
        return callsCount == 0;
    }
}
