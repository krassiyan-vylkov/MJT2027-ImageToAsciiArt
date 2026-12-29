package bg.sofia.uni.fmi.mjt.asciiart.ramp;

public class DensityRamp implements CharacterRamp {
    private static final String RAMP = " .:-=+*#%@";
    private static final double MAX_BRIGHTNESS = 255.0;
    private static final int MAX_RANGE = 255;
    private static final int MIN_RANGE = 0;
    private final boolean inverted;

    /**
     * Creates a ramp with the default mapping: a bright pixel maps to a light
     * character (a space), a dark pixel maps to a dense character ('@').
     */
    public DensityRamp() {
        inverted = false;
    }

    /**
     * Creates a ramp whose mapping may be inverted.
     *
     * @param inverted if true, the mapping is flipped: a bright pixel maps to a
     *                 dense character and a dark pixel maps to a light one.
     */
    public DensityRamp(boolean inverted) {
        this.inverted = inverted;
    }

    @Override
    public char charFor(int brightness) {
        if (brightness < MIN_RANGE || brightness > MAX_RANGE) {
            throw new IllegalArgumentException("Brightness must be in the range of [0,255]");
        }

        int index;
        if (!inverted) {
            index = Math.toIntExact(Math.round(
                    (MAX_BRIGHTNESS - brightness) / MAX_BRIGHTNESS * (RAMP.length() - 1)));
        } else {
            index = Math.toIntExact(Math.round(
                    brightness / MAX_BRIGHTNESS * (RAMP.length() - 1)));
        }
        return RAMP.charAt(index);
    }
}
