package chrominox.domains.generators;

import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class DefaultChrominoGeneratorTest {
    @Test
    void should_generate_80_unique_chrominoes() {
        var generator = new DefaultChrominoGenerator();

        var actual = generator.generateChrominoes();
        var actualToSet = Set.copyOf(actual);

        assertEquals(80, actual.size());
        assertEquals(80, actualToSet.size());
    }

    @Test
    void should_generate_5_uniques_cameleons() {
        var generator = new DefaultChrominoGenerator();
        var chrominoesSet = new HashSet<>();

        for(var chromino : generator.generateChrominoes()) {
            if(chromino.isCameleon()) {
                chrominoesSet.add(chromino);
            }
        }

        assertEquals(5, chrominoesSet.size());
    }

    @Test
    void should_generate_chrominoes_in_a_random_order() {
        var generator = new DefaultChrominoGenerator();
        var firstGeneration = generator.generateChrominoes();
        var secondGeneration = generator.generateChrominoes();
        var notAtTheSameIndexCount = 0;

        for(var chromino : firstGeneration) {
            var firstIndex = firstGeneration.indexOf(chromino);
            var secondIndex = secondGeneration.indexOf(chromino);
            if(firstIndex != secondIndex) {
                ++notAtTheSameIndexCount;
            }
        }

        //Au moins 10% des chrominos n'occupent pas la même position
        assertTrue(notAtTheSameIndexCount > 8);
    }
}
