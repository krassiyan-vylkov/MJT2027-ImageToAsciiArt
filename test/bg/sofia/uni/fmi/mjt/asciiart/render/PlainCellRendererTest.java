package bg.sofia.uni.fmi.mjt.asciiart.render;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PlainCellRendererTest {
    private final CellRenderer plainRenderer = new PlainCellRenderer();

    @Test
    void testAppendCallRejectsNullOutputBuilder() {
        assertThrows(IllegalArgumentException.class, () -> plainRenderer.appendCell(null, ' ', 0x00000000),
                "Should throw when giving null StringBuilder as output");
    }

    @Test
    void testEndRowRejectsNullOutputBuilder() {
        assertThrows(IllegalArgumentException.class, () -> plainRenderer.endRow(null),
                "Should throw when giving null StringBuilder as output");
    }

    @Test
    void testAppendCallCorrectlyAppendsSymbol() {
        StringBuilder output = new StringBuilder("@");
        plainRenderer.appendCell(output, '#', 0x00000000);
        assertEquals("@#", output.toString(),
                "AppendCell for plain renderer should append only the given symbol at the end");
    }

    @Test
    void testEndRowDoesntChangeOutput() {
        StringBuilder output = new StringBuilder("@");
        plainRenderer.endRow(output);
        assertEquals("@", output.toString(),
                "EndRow for plain renderer should keep the output unchanged");
    }
}
