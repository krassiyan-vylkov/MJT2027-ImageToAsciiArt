package bg.sofia.uni.fmi.mjt.asciiart.brightness;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LuminanceBrightnessTest {
    private final BrightnessConverter converter = new LuminanceBrightness();

    @Test
    void testBrightnessWithBlack() {
        assertEquals(0, converter.brightness(0x00000000), "Black should have a brightness of 0");
    }
    @Test
    void testBrightnessWithWhite(){
        assertEquals(255, converter.brightness(0x00FFFFFF), "White should have a brightness of 255");
    }
    @Test
    void testBrightnessWithRed(){
        assertEquals(76, converter.brightness(0x00FF0000), "Red should have a brightness of 76");
    }
}
