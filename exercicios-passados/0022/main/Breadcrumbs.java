// Builds the breadcrumb shown on every product page ("Electronics > Computers > Laptops")
// from the rows of the categories table. This is the version running in production today.
public final class Breadcrumbs {

    private Breadcrumbs() {
    }

    // Part 3
    public static String path(CategoryRow[] rows, int id) {
        return path(rows, id, id, 0);
    }

    private static String path(CategoryRow[] rows, int id, int requestedId, int steps) {
        if (steps > rows.length) {
            throw new IllegalStateException("Category cycle detected from id " + requestedId);
        }

        CategoryRow row = find(rows, id);
        if (row.parentId() == 0) {
            return row.name();
        }
        return path(rows, row.parentId(), requestedId, steps + 1) + " > " + row.name();
    }



    // Challenge
    public static boolean wouldCreateCycle(CategoryRow[] rows, int id, int newParentId) {
        throw new UnsupportedOperationException("TODO: challenge");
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
