import java.util.List;

// One node of the shop's category tree: the products listed directly in it,
// plus its subcategories (an empty list when it has none).
public record Category(String name, int products, List<Category> children) {
    // Products in this category and in every category below it (the lesson's example).
    public int totalProducts() {
        int total = products;
        for (Category child : children) {
            total += child.totalProducts();
        }
        return total;
    }

    // Part 1
    public int maxDepth() {
        int depth = 0;

        for (Category child : children) {
            int childMaxDepth = child.maxDepth();
            if (childMaxDepth > depth) {
                depth = childMaxDepth;
            }
        }

        return depth + 1;
    }


    // Part 2
    public String pathTo(String target) {
        if (target == null) {
            throw new IllegalArgumentException("Category name is required");
        }
        String path = findPath(target);
        if (path == null) {
            throw new IllegalArgumentException("Category not found: " + target);
        }
        return path;
    }

    // Returns the path from this category down to target, or null if target is not below here.
    private String findPath(String target) {
        // 1. Am I the target?  -> return my name
        if (name().equals(target)) {
            return name();
        }

        // 2. Ask each child, in order:
        //      String childPath = child.findPath(target);
        //      if the child found it -> return my name + " > " + childPath
        for (Category child : children) {
            String childPath = child.findPath(target);

            if(childPath != null) {
                return name() + " > " + childPath;
            }
        }

        // 3. No child found it -> return null
        return null;
    }

}
