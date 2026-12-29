package bg.sofia.uni.fmi.mjt.asciiart.ramp;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DensityRampTest {
    private final CharacterRamp defaultRamp = new DensityRamp();
    private final CharacterRamp inverterRamp = new DensityRamp(true);

    @Test
    void testCharForRejectsOutOfBoundsBrightness() {
        assertThrows(IllegalArgumentException.class, () -> defaultRamp.charFor(-1),
                "CharFor works with brightness in the interval [0, 255]");
        assertThrows(IllegalArgumentException.class, () -> defaultRamp.charFor(256),
                "CharFor works with brightness in the interval [0, 255]");
    }

    @Test
    void testCharForWithDefaultRamp() {
        assertEquals(' ', defaultRamp.charFor(255),
                "Default ramp should assign ' ' to highest brightness of 255");
        assertEquals('@', defaultRamp.charFor(0),
                "Default ramp should assign '@' to lowest brightness of 0");
        assertEquals('#', defaultRamp.charFor(50),
                "Default ramp should assign higher index '#' to low brightness of 50");
    }

    @Test
    void testCharForWithInvertedRamp() {
        assertEquals('@', inverterRamp.charFor(255),
                "Inverted ramp should assign '@' to highest brightness of 255");
        assertEquals(' ', inverterRamp.charFor(0),
                "Inverted ramp should assign ' ' to lowest brightness of 0");
        assertEquals(':', inverterRamp.charFor(50),
                "Inverted ramp should assign higher index ':' to low brightness of 50");
    }
}
