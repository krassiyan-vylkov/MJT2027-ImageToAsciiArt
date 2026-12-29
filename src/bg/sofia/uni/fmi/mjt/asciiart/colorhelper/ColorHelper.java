package bg.sofia.uni.fmi.mjt.asciiart.colorhelper;

public final class ColorHelper {
    private static final int RED_SHIFT = 16;
    private static final int GREEN_SHIFT = 8;
    private static final int BIT_MASK = 0xFF;

    private ColorHelper() {
    }

    public static int getRed(int rgb) {
        return (rgb >> RED_SHIFT) & BIT_MASK;
    }

    public static int getGreen(int rgb) {
        return (rgb >> GREEN_SHIFT) & BIT_MASK;
    }

    public static int getBlue(int rgb) {
        return rgb & BIT_MASK;
    }

    public static int toRgb(int red, int green, int blue) {
        return (red << RED_SHIFT) | (green << GREEN_SHIFT) | blue;
    }
}
