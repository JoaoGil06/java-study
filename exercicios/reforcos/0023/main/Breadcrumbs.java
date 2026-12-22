// Reads the category tree from the rows of the categories table.
public final class Breadcrumbs {

    private Breadcrumbs() {
    }

    // Exercise C: nothing is given. Write it from scratch.
    public static int levelOf(CategoryRow[] rows, int id) {
        throw new UnsupportedOperationException("TODO: Exercise C");
    }

    private static CategoryRow find(CategoryRow[] rows, int id) {
        for (CategoryRow row : rows) {
            if (row.id() == id) {
                return row;
            }
        }
        throw new IllegalArgumentException("Unknown category id: " + id);
    }
}
