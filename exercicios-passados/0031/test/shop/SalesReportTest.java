package shop;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SalesReportTest {

    @Test
    void addsTheUnitsOfEachSku() {
        assertEquals(Map.of("MUG", 5, "CAP", 1), SalesReport.unitsPerSku(List.of(
                new OrderLine("MUG", 2), new OrderLine("CAP", 1), new OrderLine("MUG", 3))));
    }

    @Test
    void noLinesGivesAnEmptyMap() {
        assertEquals(Map.of(), SalesReport.unitsPerSku(List.of()));
    }

    @Test
    void rejectsNullLines() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> SalesReport.unitsPerSku(null));
        assertEquals("Lines are required", e.getMessage());
    }
}
