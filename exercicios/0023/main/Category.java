import java.util.List;

// One node of the shop's category tree: the products listed directly in it,
// plus its subcategories (an empty list when it has none).
public record Category(String name, int products, List<Category> children) {
    // Products in this category and in every category below it (Lesson 22's example).
    public int totalProducts() {
        int total = products;
        for (Category child : children) {
            total += child.totalProducts();
        }
        return total;
    }

    // Exercise A: replace the throw with the skeleton below and fill in the blanks A to F.
    public int levelOf(String target) {
        if (target == null) {
            throw new IllegalArgumentException("Category name is required");
        }
        int startingPosition = 1; // Começa sempre daqui, independentemente de estarmos no nivel 1 ou 10, porque contamos a partir de onde nos perguntam.
        int level = levelOf(target, startingPosition);

        if (level == 0) {
            throw new IllegalArgumentException("Category not found: " + target);
        }
        return level;
    }

    // The level of target (this category is at the given level), or 0 if target is not here or below.
     private int levelOf(String target, int level) {
         if (target.equals(name())) {
             return level;
         }

         for (Category child : children) {
             int childLevel = child.levelOf(target, level + 1 );

             // Enquanto o filho devolver algo diferente de 0, quer dizer que encontrou
             // Se não, vai retornar 0 para cima, é o que está na linha 45
             if (childLevel != 0) {
                 return childLevel;
             }

         }
         return 0;
     }


    // Exercise B: only the private method's signature is given.
    public int hiddenInMenu(int menuLevels) {
        if(menuLevels < 1) {
            throw new IllegalArgumentException("Menu levels must be at least 1");
        }

        return hiddenInMenu(menuLevels, 1);
    }

    private int hiddenInMenu(int menuLevels, int level) {
        int total = 0;

        if(level > menuLevels) {
            total = 1;
        }

        for(Category child : children) {
            int numberOfCategories = child.hiddenInMenu(menuLevels, level + 1);

            total += numberOfCategories;
        }

        return total;
    }



}
