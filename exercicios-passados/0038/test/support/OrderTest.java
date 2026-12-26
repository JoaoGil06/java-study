package support;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OrderTest {

    // Step 1
    @Test
    void aShippedOrderHasTracking() {
        assertEquals(Optional.of("CTT-77"), new Order("A-2", "C-102", "CTT-77").tracking());
    }

    @Test
    void anOrderInTheWarehouseHasNoTracking() {
        assertEquals(Optional.empty(), new Order("A-3", "C-101", null).tracking());
    }
}
