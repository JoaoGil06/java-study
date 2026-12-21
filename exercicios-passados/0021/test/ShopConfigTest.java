import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ShopConfigTest {

    @Test
    void readsANumber() {
        assertEquals(30, ShopConfig.parseMaxLines("30"));
    }

    @Test
    void ignoresSpacesAround() {
        assertEquals(30, ShopConfig.parseMaxLines(" 30 "));
    }

    @Test
    void defaultsTo20WhenMissing() {
        assertEquals(20, ShopConfig.parseMaxLines(null));
    }

    @Test
    void defaultsTo20WhenBlank() {
        assertEquals(20, ShopConfig.parseMaxLines("   "));
    }

    @Test
    void rejectsText() {
        IllegalStateException e = assertThrows(IllegalStateException.class,
                () -> ShopConfig.parseMaxLines("twenty"));

        assertEquals("Invalid shop.maxLines: twenty", e.getMessage());
    }

    @Test
    void rejectsZero() {
        IllegalStateException e = assertThrows(IllegalStateException.class,
                () -> ShopConfig.parseMaxLines(" 0 "));

        assertEquals("Invalid shop.maxLines: 0", e.getMessage());
    }
}
