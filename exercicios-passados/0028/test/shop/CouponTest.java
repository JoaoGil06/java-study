package shop;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CouponTest {

    @Test
    void sameCodeAndSamePercentAreEqual() {
        Coupon a = new Coupon("XMAS10", new BigDecimal("10"));
        Coupon b = new Coupon("XMAS10", new BigDecimal("10.00"));
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    void hashSetKeepsTheSameCouponOnce() {
        Set<Coupon> active = new HashSet<>();
        active.add(new Coupon("XMAS10", new BigDecimal("10")));
        active.add(new Coupon("XMAS10", new BigDecimal("10.0")));
        assertEquals(1, active.size());
    }

    @Test
    void percentAlwaysHasTwoDecimals() {
        assertEquals(new BigDecimal("10.00"), new Coupon("XMAS10", new BigDecimal("10")).percent());
        assertEquals(new BigDecimal("12.50"), new Coupon("SUMMER", new BigDecimal("12.5")).percent());
    }

    @Test
    void codeIsCaseSensitive() {
        assertNotEquals(new Coupon("XMAS10", new BigDecimal("10")), new Coupon("xmas10", new BigDecimal("10")));
    }

    @Test
    void differentPercentIsAnotherCoupon() {
        assertNotEquals(new Coupon("XMAS10", new BigDecimal("10")), new Coupon("XMAS10", new BigDecimal("10.01")));
    }

    @Test
    void nullPercentIsRejected() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> new Coupon("XMAS10", null));
        assertEquals("Percent is required", e.getMessage());
    }

    @Test
    void moreThanTwoDecimalsIsRejected() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> new Coupon("XMAS10", new BigDecimal("12.345")));
        assertEquals("Percent must have at most 2 decimals", e.getMessage());
    }
}
