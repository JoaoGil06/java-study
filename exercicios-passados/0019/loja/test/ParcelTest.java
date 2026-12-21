import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ParcelTest {

    @Test
    void roundsWeightToThreeDecimalsHalfUp() {
        Parcel parcel = new Parcel("P-1", new BigDecimal("1.2345"));

        assertEquals(new BigDecimal("1.235"), parcel.weightKg());
    }

    @Test
    void rejectsWeightThatRoundsToZero() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> new Parcel("P-2", new BigDecimal("0.0004")));

        assertEquals("Weight must be positive", e.getMessage());
    }

    @Test
    void rejectsNullWeight() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> new Parcel("P-3", null));

        assertEquals("Weight must be positive", e.getMessage());
    }

    @Test
    void rejectsBlankId() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> new Parcel("   ", new BigDecimal("1.000")));

        assertEquals("Parcel id is required", e.getMessage());
    }
}
