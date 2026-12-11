package pl.edu.pg.neurochord;

import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;

/**
 * Pojedynczy bodziec audiowizualny w grze.
 * Łączy zestaw częstotliwości akordu z kształtem i nazwą na ekranie,
 * żeby elementy były czytelne także bez polegania na samym kolorze.
 *
 * @author Michał Spryszyński
 */
public class ChordStimulus {

    /**
     * Kształt przypisany do danego akordu.
     */
    public enum ShapeType {
        CIRCLE,
        TRIANGLE,
        SQUARE,
        DIAMOND,
        HEXAGON,
        STAR
    }

    private final String id;
    private final String shortKey;
    private final String chordTitle;
    private final String chordName;
    private final String buttonLabel;
    private final String shapeDescription;
    private final double[] frequenciesHz;
    private final ShapeType shapeType;

    @DrawableRes
    private final int shapeDrawableResId;

    @ColorRes
    private final int accentColorResId;

    @ColorRes
    private final int highContrastColorResId;

    public ChordStimulus(
            String id,
            String shortKey,
            String chordTitle,
            String chordName,
            String buttonLabel,
            String shapeDescription,
            double[] frequenciesHz,
            ShapeType shapeType,
            @DrawableRes int shapeDrawableResId,
            @ColorRes int accentColorResId,
            @ColorRes int highContrastColorResId) {
        this.id = id;
        this.shortKey = shortKey;
        this.chordTitle = chordTitle;
        this.chordName = chordName;
        this.buttonLabel = buttonLabel;
        this.shapeDescription = shapeDescription;
        this.frequenciesHz = frequenciesHz.clone();
        this.shapeType = shapeType;
        this.shapeDrawableResId = shapeDrawableResId;
        this.accentColorResId = accentColorResId;
        this.highContrastColorResId = highContrastColorResId;
    }

    public String getId() {
        return id;
    }

    public String getShortKey() {
        return shortKey;
    }

    public String getChordTitle() {
        return chordTitle;
    }

    public String getChordName() {
        return chordName;
    }

    public String getButtonLabel() {
        return buttonLabel;
    }

    public String getShapeDescription() {
        return shapeDescription;
    }

    public double[] getFrequenciesHz() {
        return frequenciesHz.clone();
    }

    public ShapeType getShapeType() {
        return shapeType;
    }

    @DrawableRes
    public int getShapeDrawableResId() {
        return shapeDrawableResId;
    }

    @ColorRes
    public int getAccentColorResId() {
        return accentColorResId;
    }

    @ColorRes
    public int getHighContrastColorResId() {
        return highContrastColorResId;
    }
}
