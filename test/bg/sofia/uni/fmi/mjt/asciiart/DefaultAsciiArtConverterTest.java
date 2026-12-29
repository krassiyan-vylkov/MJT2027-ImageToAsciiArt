package bg.sofia.uni.fmi.mjt.asciiart;

import bg.sofia.uni.fmi.mjt.asciiart.brightness.LuminanceBrightness;
import bg.sofia.uni.fmi.mjt.asciiart.ramp.DensityRamp;
import bg.sofia.uni.fmi.mjt.asciiart.render.AnsiColorCellRenderer;
import bg.sofia.uni.fmi.mjt.asciiart.render.PlainCellRenderer;
import org.junit.jupiter.api.Test;

import java.awt.image.BufferedImage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DefaultAsciiArtConverterTest {
    private final AsciiArtConverter converter = new DefaultAsciiArtConverter(
            new LuminanceBrightness(), new DensityRamp(), new PlainCellRenderer());

    private static BufferedImage image(int width, int height, int rgb) {
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                image.setRGB(x, y, rgb);
            }
        }
        return image;
    }

    @Test
    void testConstructorRejectsNullInputValues() {
        assertThrows(IllegalArgumentException.class, () -> new DefaultAsciiArtConverter(null, new DensityRamp(), new PlainCellRenderer()),
                "Constructor should throw when brightnessConverter is null");
        assertThrows(IllegalArgumentException.class, () -> new DefaultAsciiArtConverter(new LuminanceBrightness(), null, new PlainCellRenderer()),
                "Constructor should throw when ramp is null");
        assertThrows(IllegalArgumentException.class, () -> new DefaultAsciiArtConverter(new LuminanceBrightness(), new DensityRamp(), null),
                "Constructor should throw when renderer is null");
    }

    @Test
    void testConvertRejectsInvalidInputValues() {
        BufferedImage image = image(10, 10, 0x00000000);

        assertThrows(IllegalArgumentException.class, () -> converter.convert(null, 10),
                "Convert should throw when the buffered image is null");
        assertThrows(IllegalArgumentException.class, () -> converter.convert(image, -1),
                "Convert should throw when the width is outside the range [1, imageWidth]");
        assertThrows(IllegalArgumentException.class, () -> converter.convert(image, 11),
                "Convert should throw when the width is outside the range [1, imageWidth]");
    }

    @Test
    void testConvertWithBlackImage() {
        assertEquals("@@@@" + System.lineSeparator() + "@@@@",
                converter.convert(image(4, 4, 0xFF000000), 4),
                "Default convert with small black image should produce the correct ASCII art");
    }

    @Test
    void testConvertWithWhiteImage() {
        assertEquals("    " + System.lineSeparator() + "    ",
                converter.convert(image(4, 4, 0xFFFFFFFF), 4),
                "Default convert with small white image should produce the correct ASCII art");
    }

    @Test
    void testConvertContrastStretchesRamp() {
        BufferedImage image = image(4, 2, 0xFF646464);
        image.setRGB(2, 0, 0xFFC8C8C8);
        image.setRGB(2, 1, 0xFFC8C8C8);
        image.setRGB(3, 0, 0xFFC8C8C8);
        image.setRGB(3, 1, 0xFFC8C8C8);

        assertEquals("@@  ", converter.convert(image, 4),
                "The contrast should be properly stretched for colored images");
    }

    @Test
    void testConvertWithColorRenderer() {
        AsciiArtConverter coloredConverter = new DefaultAsciiArtConverter(
                new LuminanceBrightness(), new DensityRamp(), new AnsiColorCellRenderer());
        BufferedImage image = image(2, 2, 0xFF646464);
        image.setRGB(1, 0, 0xFFC8C8C8);
        image.setRGB(1, 1, 0xFFC8C8C8);

        assertEquals("\u001B[38;2;100;100;100m@\u001B[38;2;200;200;200m \u001B[0m", coloredConverter.convert(image, 2),
                "Convert with colored renderer should correctly apply ansi color and end row");
    }
}
