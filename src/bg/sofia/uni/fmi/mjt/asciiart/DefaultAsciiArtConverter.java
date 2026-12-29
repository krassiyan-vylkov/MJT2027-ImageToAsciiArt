package bg.sofia.uni.fmi.mjt.asciiart;

import bg.sofia.uni.fmi.mjt.asciiart.brightness.BrightnessConverter;
import bg.sofia.uni.fmi.mjt.asciiart.colorhelper.ColorHelper;
import bg.sofia.uni.fmi.mjt.asciiart.ramp.CharacterRamp;
import bg.sofia.uni.fmi.mjt.asciiart.render.CellRenderer;

import java.awt.image.BufferedImage;

public class DefaultAsciiArtConverter implements AsciiArtConverter {
    private static final int CELL_CORRECTION = 2;
    private static final int MAX_BRIGHTNESS = 255;
    private final BrightnessConverter brightnessConverter;
    private final CharacterRamp ramp;
    private final CellRenderer renderer;

    /**
     * @throws IllegalArgumentException if brightnessConverter, ramp, or renderer is null
     */
    public DefaultAsciiArtConverter(BrightnessConverter brightnessConverter,
                                    CharacterRamp ramp,
                                    CellRenderer renderer) {
        if (brightnessConverter == null) {
            throw new IllegalArgumentException("BrightnessConverter must not be null");
        }
        if (ramp == null) {
            throw new IllegalArgumentException("Ramp must not be null");
        }
        if (renderer == null) {
            throw new IllegalArgumentException("Renderer must not be null");
        }

        this.brightnessConverter = brightnessConverter;
        this.ramp = ramp;
        this.renderer = renderer;
    }

    @Override
    public String convert(BufferedImage image, int outputWidth) {
        if (image == null) {
            throw new IllegalArgumentException("Image must not be null");
        }
        if (outputWidth <= 0 || outputWidth > image.getWidth()) {
            throw new IllegalArgumentException("Output width must not be negative or bigger than original width");
        }

        int cellWidth = image.getWidth() / outputWidth;
        int cellHeight = cellWidth * CELL_CORRECTION;
        int cols = image.getWidth() / cellWidth;
        int rows = image.getHeight() / cellHeight;

        int[][] colors = new int[rows][cols];
        int[][] brightness = new int[rows][cols];
        fillCells(image, cellWidth, cellHeight, colors, brightness);

        stretchContrast(brightness, cols, rows);

        StringBuilder output = new StringBuilder();
        render(brightness, colors, rows, cols, output);
        return output.toString();
    }

    private void fillCells(BufferedImage image, int cellWidth, int cellHeight,
                           int[][] colors, int[][] brightness) {
        for (int row = 0; row < colors.length; row++) {
            for (int col = 0; col < colors[row].length; col++) {
                int startingX = col * cellWidth;
                int startingY = row * cellHeight;
                colors[row][col] = calculateAverageColor(startingX, startingY, cellWidth, cellHeight, image);
                brightness[row][col] = brightnessConverter.brightness(colors[row][col]);
            }
        }
    }

    private int calculateAverageColor(int startingX, int startingY,
                                      int cellWidth, int cellHeight, BufferedImage image) {
        long redSum = 0;
        long greenSum = 0;
        long blueSum = 0;

        for (int x = startingX; x < startingX + cellWidth; x++) {
            for (int y = startingY; y < startingY + cellHeight; y++) {
                int rgb = image.getRGB(x, y);
                redSum += ColorHelper.getRed(rgb);
                greenSum += ColorHelper.getGreen(rgb);
                blueSum += ColorHelper.getBlue(rgb);
            }
        }

        int numberOfPixels = cellHeight * cellWidth;
        int avgRed = Math.toIntExact(Math.round((double) redSum / numberOfPixels));
        int avgGreen = Math.toIntExact(Math.round((double) greenSum / numberOfPixels));
        int avgBlue = Math.toIntExact(Math.round((double) blueSum / numberOfPixels));

        return ColorHelper.toRgb(avgRed, avgGreen, avgBlue);
    }

    private void stretchContrast(int[][] brightness, int cols, int rows) {
        int maxColor = Integer.MIN_VALUE;
        int minColor = Integer.MAX_VALUE;

        for (int[] row : brightness) {
            for (int color : row) {
                if (minColor > color) {
                    minColor = color;
                }
                if (maxColor < color) {
                    maxColor = color;
                }
            }
        }

        if (minColor == maxColor) {
            return;
        }

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                double stretched =
                        (double) ((brightness[row][col] - minColor) * MAX_BRIGHTNESS) / (maxColor - minColor);
                brightness[row][col] = Math.toIntExact(Math.round(stretched));
            }
        }
    }

    private void render(int[][] brightness, int[][] colors, int rows, int cols, StringBuilder output) {
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                char nextSymbol = ramp.charFor(brightness[row][col]);
                renderer.appendCell(output, nextSymbol, colors[row][col]);
            }
            renderer.endRow(output);
            if (row != rows - 1) {
                output.append(System.lineSeparator());
            }

        }
    }
}