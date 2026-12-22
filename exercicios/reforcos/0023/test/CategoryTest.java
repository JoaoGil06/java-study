import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CategoryTest {

    // Electronics            level 1
    // ├── Computers          level 2
    // │   ├── Laptops        level 3
    // │   └── Desktops       level 3
    // └── Phones             level 2
    private final Category laptops = new Category("Laptops", 12, List.of());
    private final Category desktops = new Category("Desktops", 4, List.of());
    private final Category computers = new Category("Computers", 1, List.of(laptops, desktops));
    private final Category phones = new Category("Phones", 9, List.of());
    private final Category electronics = new Category("Electronics", 2, List.of(computers, phones));

    // ---- Exercise A: levelOf ----

    @Test
    void theCategoryItselfIsLevel1() {
        assertEquals(1, electronics.levelOf("Electronics"));
    }

    @Test
    void laptopsIsLevel3() {
        assertEquals(3, electronics.levelOf("Laptops"));
    }

    @Test
    void phonesIsLevel2EvenThoughItComesAfterADeeperBranch() {
        assertEquals(2, electronics.levelOf("Phones"));
    }

    @Test
    void nameMustMatchExactly() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> electronics.levelOf("laptops"));

        assertEquals("Category not found: laptops", e.getMessage());
    }

    @Test
    void nullTarget() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> electronics.levelOf(null));

        assertEquals("Category name is required", e.getMessage());
    }

    // ---- Exercise B: hiddenInMenu ----

    @Test
    void twoLevelMenuHidesLaptopsAndDesktops() {
        assertEquals(2, electronics.hiddenInMenu(2));
    }

    @Test
    void threeLevelMenuHidesNothing() {
        assertEquals(0, electronics.hiddenInMenu(3));
    }

    @Test
    void oneLevelMenuHidesEverythingBelow() {
        assertEquals(4, electronics.hiddenInMenu(1));
    }

    @Test
    void menuWithZeroLevels() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> electronics.hiddenInMenu(0));

        assertEquals("Menu levels must be at least 1", e.getMessage());
    }
}
