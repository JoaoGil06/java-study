package shop;

import java.util.ArrayList;
import java.util.List;

/**
 * One page of a longer list, as an API returns it: page 0 is the first.
 */
public class Page<T> {

    List<T> allItems;
    private int pageNumber;
    private int pageSize;

    // Part B
    public Page(List<T> allItems, int pageNumber, int pageSize) {
        if(allItems == null) {
            throw new IllegalArgumentException("Items are required");
        }

        if(pageSize <= 0) {
            throw new IllegalArgumentException("Page size must be at least 1");
        }

        if(pageNumber < 0) {
            throw new IllegalArgumentException("Page number must not be negative");
        }

        this.allItems = allItems;
        this.pageNumber = pageNumber;
        this.pageSize = pageSize;
    }

    // Part B
    public List<T> items() {
        List<T> pageItems = new ArrayList<>();

        long start = (long) pageNumber * pageSize;
        long end = start + pageSize;

        for (long i = start; i < end && i < allItems.size(); i++) {
            pageItems.add(allItems.get((int) i));
        }

        return pageItems;
    }

    // Part B
    public int totalPages() {
        int pages = allItems.size() / pageSize;

        if (allItems.size() % pageSize != 0) {
            pages++;
        }

        return pages;
    }

    // Part B
    public boolean hasNext() {
        return pageNumber < totalPages() - 1;
    }
}
