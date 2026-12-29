package bg.sofia.uni.fmi.mjt.asciiart.brightness;

import bg.sofia.uni.fmi.mjt.asciiart.colorhelper.ColorHelper;

public class LuminanceBrightness implements BrightnessConverter {
    private static final double RED_WEIGHT = 0.299;
    private static final double GREEN_WEIGHT = 0.587;
    private static final double BLUE_WEIGHT = 0.114;

    private static final int MIN_BRIGHTNESS = 0;
    private static final int MAX_BRIGHTNESS = 255;

    @Override
    public int brightness(int rgb) {
        int redValue = ColorHelper.getRed(rgb);
        int greenValue = ColorHelper.getGreen(rgb);
        int blueValue = ColorHelper.getBlue(rgb);

        double luminance = redValue * RED_WEIGHT + greenValue * GREEN_WEIGHT + blueValue * BLUE_WEIGHT;
        int roundedLuminance  = (int) Math.round(luminance);
        return Math.clamp(roundedLuminance, MIN_BRIGHTNESS, MAX_BRIGHTNESS);
    }
}
