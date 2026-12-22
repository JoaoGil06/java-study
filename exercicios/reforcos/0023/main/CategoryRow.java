// One row of the categories table, as it comes from the database.
// parentId 0 means "no parent": the category is a root.
public record CategoryRow(int id, String name, int parentId) {
}
