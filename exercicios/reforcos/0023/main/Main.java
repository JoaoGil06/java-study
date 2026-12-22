import java.util.List;

public class Main {

    public static void main(String[] args) {
        Category laptops = new Category("Laptops", 12, List.of());
        Category desktops = new Category("Desktops", 4, List.of());
        Category computers = new Category("Computers", 1, List.of(laptops, desktops));
        Category phones = new Category("Phones", 9, List.of());
        Category electronics = new Category("Electronics", 2, List.of(computers, phones));

        System.out.println("Laptops is at level " + electronics.levelOf("Laptops"));
        System.out.println("Hidden in a 2-level menu: " + electronics.hiddenInMenu(2));

        CategoryRow[] rows = {
                new CategoryRow(1, "Electronics", 0),
                new CategoryRow(2, "Computers", 1),
                new CategoryRow(3, "Laptops", 2),
                new CategoryRow(4, "Phones", 1)
        };
        System.out.println("Row 3 is at level " + Breadcrumbs.levelOf(rows, 3));

        CategoryRow[] corrupted = {
                new CategoryRow(1, "Electronics", 3),
                new CategoryRow(2, "Computers", 1),
                new CategoryRow(3, "Laptops", 2),
                new CategoryRow(4, "Phones", 1)
        };
        try {
            System.out.println(Breadcrumbs.levelOf(corrupted, 3));
        } catch (IllegalStateException e) {
            System.out.println("corrupted: " + e.getMessage());
        }
    }

}

