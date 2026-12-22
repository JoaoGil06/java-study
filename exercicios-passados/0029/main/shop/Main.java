package shop;

public class Main {
    public static void main(String[] args) {
        SkuList skus = new SkuList();
        skus.add("MUG");
        skus.add("TSHIRT");
        skus.add("CAP");
        System.out.println("Size: " + skus.size() + ", capacity: " + skus.capacity());
        System.out.println("Second: " + skus.get(1));
        System.out.println("Has CAP: " + skus.contains("CAP"));
        System.out.println("Removed: " + skus.removeAt(0));
        System.out.println("First now: " + skus.get(0) + ", size: " + skus.size());

        //List<Integer> todayInCents = List.of(4990, 1250, -1250, 2000);
        //System.out.println("Running totals: " + SalesReport.runningTotals(todayInCents));
    }
}
