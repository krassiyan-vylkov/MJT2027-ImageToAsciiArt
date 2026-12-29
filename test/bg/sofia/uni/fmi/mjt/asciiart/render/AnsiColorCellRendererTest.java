package bg.sofia.uni.fmi.mjt.asciiart.render;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class AnsiColorCellRendererTest {
    private final CellRenderer colorRenderer = new AnsiColorCellRenderer();

    @Test
    void testAppendCallRejectsNullOutputBuilder() {
        assertThrows(IllegalArgumentException.class, () -> colorRenderer.appendCell(null, ' ', 0x00000000),
                "Should throw when giving null StringBuilder as output");
    }

    @Test
    void testEndRowRejectsNullOutputBuilder() {
        assertThrows(IllegalArgumentException.class, () -> colorRenderer.endRow(null),
                "Should throw when giving null StringBuilder as output");
    }

    @Test
    void testAppendCallCorrectlyAppendsSymbol() {
        StringBuilder output = new StringBuilder("@");
        colorRenderer.appendCell(output, '#', 0x00000000);
        assertEquals("@\u001B[38;2;0;0;0m#", output.toString(),
                "AppendCell for colored renderer should append the ansi colours and symbol at the end");
    }

    @Test
    void testEndRowDoesntChangeOutput() {
        StringBuilder output = new StringBuilder("@");
        colorRenderer.endRow(output);
        assertEquals("@\u001B[0m", output.toString(),
                "EndRow for colored renderer should add the ansi escape row at the end");
    }
}
