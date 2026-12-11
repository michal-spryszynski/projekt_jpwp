package pl.edu.pg.neurochord;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Lista wszystkich akordów dostępnych w aplikacji.
 * Częstotliwości podane są w stroju równomiernie temperowanym (A4 = 440 Hz).
 */
public final class ChordCatalog {

    private ChordCatalog() {
    }

    /**
     * Zwraca pełną listę 6 akordów w kolejności odblokowywania na poziomach.
     */
    public static List<ChordStimulus> getAllChords() {
        List<ChordStimulus> all = new ArrayList<>(6);

        // Akord A: C-dur (C4, E4, G4)
        all.add(new ChordStimulus(
                "CHORD_A",
                "A",
                "C-dur",
                "AKORD A · C-dur",
                "A · C-dur",
                "Koło, Akord A, C-dur",
                new double[]{261.63, 329.63, 392.00},
                ChordStimulus.ShapeType.CIRCLE,
                R.drawable.ic_shape_circle,
                R.color.chord_a_accent,
                R.color.hc_chord_a
        ));

        // Akord B: a-moll (A3, C4, E4)
        all.add(new ChordStimulus(
                "CHORD_B",
                "B",
                "a-moll",
                "AKORD B · a-moll",
                "B · a-moll",
                "Trójkąt, Akord B, a-moll",
                new double[]{220.00, 261.63, 329.63},
                ChordStimulus.ShapeType.TRIANGLE,
                R.drawable.ic_shape_triangle,
                R.color.chord_b_accent,
                R.color.hc_chord_b
        ));

        // Akord C: G-dur (G4, B4, D5)
        all.add(new ChordStimulus(
                "CHORD_C",
                "C",
                "G-dur",
                "AKORD C · G-dur",
                "C · G-dur",
                "Kwadrat, Akord C, G-dur",
                new double[]{392.00, 493.88, 587.33},
                ChordStimulus.ShapeType.SQUARE,
                R.drawable.ic_shape_square,
                R.color.chord_c_accent,
                R.color.hc_chord_c
        ));

        // Akord D: d-moll (D4, F4, A4)
        all.add(new ChordStimulus(
                "CHORD_D",
                "D",
                "d-moll",
                "AKORD D · d-moll",
                "D · d-moll",
                "Romb, Akord D, d-moll",
                new double[]{293.66, 349.23, 440.00},
                ChordStimulus.ShapeType.DIAMOND,
                R.drawable.ic_shape_diamond,
                R.color.chord_d_accent,
                R.color.hc_chord_d
        ));

        // Akord E: F-dur (F3, A3, C4)
        all.add(new ChordStimulus(
                "CHORD_E",
                "E",
                "F-dur",
                "AKORD E · F-dur",
                "E · F-dur",
                "Sześciokąt, Akord E, F-dur",
                new double[]{174.61, 220.00, 261.63},
                ChordStimulus.ShapeType.HEXAGON,
                R.drawable.ic_shape_hexagon,
                R.color.chord_e_accent,
                R.color.hc_chord_e
        ));

        // Akord F: E7 (E4, G#4, B4, D5) - czterodźwięk septymowy
        all.add(new ChordStimulus(
                "CHORD_F",
                "F",
                "E7",
                "AKORD F · E7",
                "F · E7",
                "Gwiazda, Akord F, E7",
                new double[]{329.63, 415.30, 493.88, 587.33},
                ChordStimulus.ShapeType.STAR,
                R.drawable.ic_shape_star,
                R.color.chord_f_accent,
                R.color.hc_chord_f
        ));

        return Collections.unmodifiableList(all);
    }

    /**
     * Zwraca podzbiór akordów aktywny na zadanym poziomie trudności (1–4).
     */
    public static List<ChordStimulus> getChordsForLevel(int level) {
        List<ChordStimulus> all = getAllChords();
        int count;
        switch (level) {
            case GameEngine.LEVEL_1:
                count = 2;
                break;
            case GameEngine.LEVEL_2:
                count = 3;
                break;
            case GameEngine.LEVEL_3:
                count = 4;
                break;
            case GameEngine.LEVEL_4:
            default:
                count = 6;
                break;
        }
        return Collections.unmodifiableList(new ArrayList<>(all.subList(0, count)));
    }
}
