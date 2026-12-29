package bg.sofia.uni.fmi.mjt.asciiart.render;

import bg.sofia.uni.fmi.mjt.asciiart.colorhelper.ColorHelper;

public class AnsiColorCellRenderer implements CellRenderer {
    private static final String PREFIX = "\u001B[38;2;";
    private static final String END_ROW = "\u001B[0m";

    @Override
    public void appendCell(StringBuilder output, char symbol, int rgb) {
        if (output == null) {
            throw new IllegalArgumentException("Output should not be null");
        }
        output.append(PREFIX)
                .append(ColorHelper.getRed(rgb)).append(";")
                .append(ColorHelper.getGreen(rgb)).append(";")
                .append(ColorHelper.getBlue(rgb)).append("m")
                .append(symbol);
    }

    @Override
    public void endRow(StringBuilder output) {
        if (output == null) {
            throw new IllegalArgumentException("Output should not be null");
        }
        output.append(END_ROW);
    }
}
