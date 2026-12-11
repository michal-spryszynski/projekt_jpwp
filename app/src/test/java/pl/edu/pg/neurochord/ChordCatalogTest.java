package pl.edu.pg.neurochord;

import org.junit.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertTrue;

public class ChordCatalogTest {

    @Test
    public void getAllChords_returnsSixDistinctChords() {
        List<ChordStimulus> all = ChordCatalog.getAllChords();
        assertEquals(6, all.size());

        Set<String> ids = new HashSet<>();
        Set<ChordStimulus.ShapeType> shapes = new HashSet<>();
        for (ChordStimulus chord : all) {
            assertTrue(ids.add(chord.getId()));
            assertTrue(shapes.add(chord.getShapeType()));
            assertTrue(chord.getFrequenciesHz().length >= 3);
            for (double freq : chord.getFrequenciesHz()) {
                assertTrue(freq > 0.0);
            }
        }
    }

    @Test
    public void getChordsForLevel_returnsExpectedCounts() {
        assertEquals(2, ChordCatalog.getChordsForLevel(GameEngine.LEVEL_1).size());
        assertEquals(3, ChordCatalog.getChordsForLevel(GameEngine.LEVEL_2).size());
        assertEquals(4, ChordCatalog.getChordsForLevel(GameEngine.LEVEL_3).size());
        assertEquals(6, ChordCatalog.getChordsForLevel(GameEngine.LEVEL_4).size());
    }

    @Test
    public void chordStimulus_defensivelyClonesFrequencies() {
        ChordStimulus first = ChordCatalog.getAllChords().get(0);
        double[] copy1 = first.getFrequenciesHz();
        double original = copy1[0];
        copy1[0] = 9999.0;
        double[] copy2 = first.getFrequenciesHz();
        assertNotSame(copy1, copy2);
        assertEquals(original, copy2[0], 0.001);
    }
}
