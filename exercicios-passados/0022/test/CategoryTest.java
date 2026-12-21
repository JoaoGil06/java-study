import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CategoryTest {

    // Electronics (2)
    // ├── Computers (1)
    // │   ├── Laptops (12)
    // │   └── Desktops (4)
    // └── Phones (9)
    private final Category laptops = new Category("Laptops", 12, List.of());
    private final Category desktops = new Category("Desktops", 4, List.of());
    private final Category computers = new Category("Computers", 1, List.of(laptops, desktops));
    private final Category phones = new Category("Phones", 9, List.of());
    private final Category electronics = new Category("Electronics", 2, List.of(computers, phones));

    @Test
    void totalProductsCountsEverySubcategory() {
        assertEquals(28, electronics.totalProducts());
    }

    // ---- Part 1: maxDepth ----

    @Test
    void leafHasDepth1() {
        assertEquals(1, laptops.maxDepth());
    }

    @Test
    void electronicsHasDepth3() {
        assertEquals(3, electronics.maxDepth());
    }

    @Test
    void depthFollowsTheDeepestBranchEvenWhenItIsNotTheFirst() {
        // Fashion > Clothing > Men > Shirts is 4 levels; Shoes, the first child, is only 2.
        Category shirts = new Category("Shirts", 7, List.of());
        Category men = new Category("Men", 0, List.of(shirts));
        Category clothing = new Category("Clothing", 3, List.of(men));
        Category shoes = new Category("Shoes", 5, List.of());
        Category fashion = new Category("Fashion", 0, List.of(shoes, clothing));

        assertEquals(4, fashion.maxDepth());
    }

    // ---- Part 2: pathTo ----

    @Test
    void pathToItselfIsJustItsName() {
        assertEquals("Electronics", electronics.pathTo("Electronics"));
    }

    @Test
    void pathToADeepCategory() {
        assertEquals("Electronics > Computers > Laptops", electronics.pathTo("Laptops"));
    }

    @Test
    void pathToACategoryInTheSecondBranch() {
        assertEquals("Electronics > Phones", electronics.pathTo("Phones"));
    }

    @Test
    void pathToAMissingCategory() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> electronics.pathTo("Cameras"));

        assertEquals("Category not found: Cameras", e.getMessage());
    }

    @Test
    void pathToNull() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> electronics.pathTo(null));

        assertEquals("Category name is required", e.getMessage());
    }
}
