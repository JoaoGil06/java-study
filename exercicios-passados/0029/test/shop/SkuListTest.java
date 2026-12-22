package shop;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SkuListTest {

    private static SkuList listOf(String... skus) {
        SkuList list = new SkuList();
        for (String sku : skus) {
            list.add(sku);
        }
        return list;
    }

    // Part A

    @Test
    void startsEmptyWithCapacity2() {
        SkuList list = new SkuList();
        assertEquals(0, list.size());
        assertEquals(2, list.capacity());
    }

    @Test
    void thirdAddDoublesTheCapacity() {
        SkuList list = listOf("MUG", "TSHIRT", "CAP");
        assertEquals(3, list.size());
        assertEquals(4, list.capacity());
    }

    @Test
    void fifthAddDoublesAgain() {
        assertEquals(8, listOf("A", "B", "C", "D", "E").capacity());
    }

    @Test
    void keepsTheOrderAfterGrowing() {
        SkuList list = listOf("A", "B", "C", "D", "E");
        assertEquals("A", list.get(0));
        assertEquals("C", list.get(2));
        assertEquals("E", list.get(4));
    }

    @Test
    void rejectsNull() {
        SkuList list = new SkuList();
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> list.add(null));
        assertEquals("Sku is required", e.getMessage());
    }

    @Test
    void getAtSizeIsOutOfBoundsEvenWithRoomLeft() {
        SkuList list = listOf("MUG", "TSHIRT", "CAP");   // size 3, capacity 4
        IndexOutOfBoundsException e = assertThrows(IndexOutOfBoundsException.class, () -> list.get(3));
        assertEquals("Index 3 out of bounds for size 3", e.getMessage());
    }

    @Test
    void negativeIndexIsOutOfBounds() {
        SkuList list = listOf("MUG");
        IndexOutOfBoundsException e = assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
        assertEquals("Index -1 out of bounds for size 1", e.getMessage());
    }

    // Part B

    @Test
    void containsFindsAnSku() {
        assertTrue(listOf("MUG", "TSHIRT", "CAP").contains("CAP"));
    }

    @Test
    void containsComparesWithEqualsNotIdentity() {
        assertTrue(listOf("MUG").contains(new String("MUG")));
    }

    @Test
    void containsNullIsFalse() {
        assertFalse(listOf("MUG").contains(null));
    }

    @Test
    void removeAtReturnsTheRemovedSku() {
        assertEquals("TSHIRT", listOf("MUG", "TSHIRT", "CAP").removeAt(1));
    }

    @Test
    void removeAtShiftsTheRestToTheLeft() {
        SkuList list = listOf("MUG", "TSHIRT", "CAP");
        list.removeAt(0);
        assertEquals(2, list.size());
        assertEquals("TSHIRT", list.get(0));
        assertEquals("CAP", list.get(1));
    }

    @Test
    void removeAtKeepsTheCapacity() {
        SkuList list = listOf("MUG", "TSHIRT", "CAP");
        list.removeAt(2);
        assertEquals(4, list.capacity());
    }

    @Test
    void removeAtOutOfBounds() {
        SkuList list = listOf("MUG", "TSHIRT");
        IndexOutOfBoundsException e = assertThrows(IndexOutOfBoundsException.class, () -> list.removeAt(2));
        assertEquals("Index 2 out of bounds for size 2", e.getMessage());
    }
}
