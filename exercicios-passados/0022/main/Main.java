import java.util.List;

public class Main {

    public static void main(String[] args) {
        Category laptops = new Category("Laptops", 12, List.of());
        Category desktops = new Category("Desktops", 4, List.of());
        Category computers = new Category("Computers", 1, List.of(laptops, desktops));
        Category phones = new Category("Phones", 9, List.of());
        Category electronics = new Category("Electronics", 2, List.of(computers, phones));

        electronics.pathTo("Laptops");

        System.out.println("Electronics: " + electronics.totalProducts() + " products");
        System.out.println("depth: " + electronics.maxDepth());
        System.out.println(electronics.pathTo("Laptops"));

        CategoryRow[] rows = {
                new CategoryRow(1, "Electronics", 0),
                new CategoryRow(2, "Computers", 1),
                new CategoryRow(3, "Laptops", 2),
                new CategoryRow(4, "Phones", 1)
        };
        System.out.println(Breadcrumbs.path(rows, 3));

        // Friday night: someone in the back office made Laptops the parent of Electronics.
        CategoryRow[] corrupted = {
                new CategoryRow(1, "Electronics", 3),
                new CategoryRow(2, "Computers", 1),
                new CategoryRow(3, "Laptops", 2),
                new CategoryRow(4, "Phones", 1)
        };
        try {
            System.out.println(Breadcrumbs.path(corrupted, 3));
        } catch (IllegalStateException e) {
            System.out.println("corrupted: " + e.getMessage());
        }
    }
}
