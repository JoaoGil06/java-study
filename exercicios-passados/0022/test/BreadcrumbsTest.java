import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BreadcrumbsTest {

    private final CategoryRow[] rows = {
            new CategoryRow(1, "Electronics", 0),
            new CategoryRow(2, "Computers", 1),
            new CategoryRow(3, "Laptops", 2),
            new CategoryRow(4, "Phones", 1)
    };

    // ---- What already works ----

    @Test
    void rootIsJustItsName() {
        assertEquals("Electronics", Breadcrumbs.path(rows, 1));
    }

    @Test
    void deepCategory() {
        assertEquals("Electronics > Computers > Laptops", Breadcrumbs.path(rows, 3));
    }

    @Test
    void unknownId() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> Breadcrumbs.path(rows, 99));

        assertEquals("Unknown category id: 99", e.getMessage());
    }

    // ---- Part 3: corrupted data ----

    @Test
    void categoryThatIsItsOwnParent() {
        CategoryRow[] corrupted = {
                new CategoryRow(1, "Electronics", 0),
                new CategoryRow(5, "Sale", 5)
        };

        IllegalStateException e = assertThrows(IllegalStateException.class,
                () -> Breadcrumbs.path(corrupted, 5));

        assertEquals("Category cycle detected from id 5", e.getMessage());
    }

    @Test
    void laptopsMadeTheParentOfElectronics() {
        CategoryRow[] corrupted = {
                new CategoryRow(1, "Electronics", 3),
                new CategoryRow(2, "Computers", 1),
                new CategoryRow(3, "Laptops", 2),
                new CategoryRow(4, "Phones", 1)
        };

        IllegalStateException e = assertThrows(IllegalStateException.class,
                () -> Breadcrumbs.path(corrupted, 3));

        assertEquals("Category cycle detected from id 3", e.getMessage());
    }

    @Test
    void cycleAboveTheStartingCategory() {
        // 3 -> 1 -> 2 -> 1 -> 2 ... : the cycle is between 1 and 2, and 3 hangs below it.
        CategoryRow[] corrupted = {
                new CategoryRow(1, "Home", 2),
                new CategoryRow(2, "Garden", 1),
                new CategoryRow(3, "Tools", 1)
        };

        IllegalStateException e = assertThrows(IllegalStateException.class,
                () -> Breadcrumbs.path(corrupted, 3));

        assertEquals("Category cycle detected from id 3", e.getMessage());
    }

    // ---- Challenge: wouldCreateCycle ----

    @Test
    void movingElectronicsUnderLaptopsCreatesACycle() {
        assertTrue(Breadcrumbs.wouldCreateCycle(rows, 1, 3));
    }
}
