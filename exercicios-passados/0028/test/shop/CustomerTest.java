package shop;

import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CustomerTest {

    private final Customer rita = new Customer("rita@shop.pt", "Rita");

    // Part A

    @Test
    void sameEmailIgnoringCaseIsTheSameCustomer() {
        Object sameRita = new Customer("Rita@Shop.pt", "Rita Silva");
        assertTrue(rita.equals(sameRita));
    }

    @Test
    void assertEqualsUsesEquals() {
        assertEquals(rita, new Customer("RITA@SHOP.PT", "Rita"));
    }

    @Test
    void differentEmailIsAnotherCustomer() {
        Object joao = new Customer("joao@shop.pt", "Rita");
        assertFalse(rita.equals(joao));
    }

    @Test
    void neverEqualToNull() {
        assertFalse(rita.equals(null));
    }

    @Test
    void neverEqualToAStringWithTheSameEmail() {
        assertFalse(rita.equals("rita@shop.pt"));
    }

    @Test
    void listFindsTheSameCustomer() {
        List<Customer> vips = List.of(rita);
        assertTrue(vips.contains(new Customer("Rita@Shop.pt", "Rita")));
    }

    // Part B

    @Test
    void sameCustomerHasTheSameHashCode() {
        Customer sameRita = new Customer("Rita@Shop.pt", "Rita Silva");
        assertEquals(rita.hashCode(), sameRita.hashCode());
    }

    @Test
    void hashSetKeepsTheSameCustomerOnce() {
        Set<Customer> newsletter = new HashSet<>();
        newsletter.add(rita);
        newsletter.add(new Customer("Rita@Shop.pt", "Rita Silva"));
        assertEquals(1, newsletter.size());
    }

    @Test
    void stillFoundInAHashSetAfterRename() {
        Set<Customer> newsletter = new HashSet<>();
        newsletter.add(rita);
        rita.rename("Rita Monteiro");
        assertTrue(newsletter.contains(rita));
    }
}
