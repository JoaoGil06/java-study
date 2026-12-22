import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BreadcrumbsTest {

    private final CategoryRow[] rows = {
            new CategoryRow(1, "Electronics", 0),
            new CategoryRow(2, "Computers", 1),
            new CategoryRow(3, "Laptops", 2),
            new CategoryRow(4, "Phones", 1)
    };

    @Test
    void rootIsLevel1() {
        assertEquals(1, Breadcrumbs.levelOf(rows, 1));
    }

    @Test
    void laptopsIsLevel3() {
        assertEquals(3, Breadcrumbs.levelOf(rows, 3));
    }

    @Test
    void unknownId() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> Breadcrumbs.levelOf(rows, 99));

        assertEquals("Unknown category id: 99", e.getMessage());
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
                () -> Breadcrumbs.levelOf(corrupted, 3));

        assertEquals("Category cycle detected from id 3", e.getMessage());
    }

    @Test
    void parentThatDoesNotExist() {
        CategoryRow[] broken = {new CategoryRow(1, "Electronics", 42)};

        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> Breadcrumbs.levelOf(broken, 1));

        assertEquals("Unknown category id: 42", e.getMessage());
    }
}
