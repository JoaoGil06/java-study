import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OrderImportTest {

    @Test
    void addsUpEveryRow() {
        String[] rows = {"MUG;3;6.75", "TSHIRT;1;19.90"};

        assertEquals(new BigDecimal("40.15"), OrderImport.total(rows));
    }

    @Test
    void emptyImportTotalsZero() {
        assertEquals(new BigDecimal("0.00"), OrderImport.total(new String[0]));
    }

    @Test
    void rejectsNullRows() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> OrderImport.total(null));

        assertEquals("Rows are required", e.getMessage());
    }

    @Test
    void rejectsZeroQuantity() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> OrderImport.total(new String[]{"MUG;0;6.75"}));

        assertEquals("Invalid row 1: MUG;0;6.75", e.getMessage());
    }

    @Test
    void skipsBlankRows() {
        String[] rows = {"MUG;1;6.75", "   ", "TSHIRT;1;19.90"};

        assertEquals(new BigDecimal("26.65"), OrderImport.total(rows));
    }

    @Test
    void skipsCommentRows() {
        String[] rows = {"# marketplace export", "MUG;2;6.75"};

        assertEquals(new BigDecimal("13.50"), OrderImport.total(rows));
    }

    @Test
    void stopsReadingAtEnd() {
        String[] rows = {"MUG;1;6.75", "END", "CAP;1;12.00"};

        assertEquals(new BigDecimal("6.75"), OrderImport.total(rows));
    }

    @Test
    void ignoresInvalidRowsAfterEnd() {
        String[] rows = {"MUG;1;6.75", "END", "this is a footer"};

        assertEquals(new BigDecimal("6.75"), OrderImport.total(rows));
    }

    @Test
    void rowNumberCountsSkippedRows() {
        String[] rows = {"# header", "", "MUG;x;6.75"};

        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> OrderImport.total(rows));

        assertEquals("Invalid row 3: MUG;x;6.75", e.getMessage());
    }
}
