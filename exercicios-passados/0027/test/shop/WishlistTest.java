package shop;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class WishlistTest {

    private static Wishlist with(int... ids) {
        Wishlist wishlist = new Wishlist();
        for (int id : ids) {
            wishlist.add(id);
        }
        return wishlist;
    }

    @Test
    void addingTheSameProductTwiceKeepsOne() {
        Wishlist wishlist = with(10, 10);
        assertEquals(List.of(10), wishlist.productIds());
    }

    @Test
    void removesTheProductWithThatId() {
        Wishlist wishlist = with(10, 3, 7);
        wishlist.removeProduct(3);
        assertEquals(List.of(10, 7), wishlist.productIds());
    }

    @Test
    void removesByIdNotByPosition() {
        Wishlist wishlist = with(10, 3, 7, 1);
        wishlist.removeProduct(1);
        assertEquals(List.of(10, 3, 7), wishlist.productIds());
    }

    @Test
    void removingAProductThatIsNotThereChangesNothing() {
        Wishlist wishlist = with(10, 3, 7);
        wishlist.removeProduct(99);
        assertEquals(List.of(10, 3, 7), wishlist.productIds());
    }
}
