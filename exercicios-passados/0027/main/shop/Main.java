package shop;

public class Main {

    public static void main(String[] args) {
        Order ritasOrder = new Order(5001L, 1042L);
        Long rita = Long.valueOf("1042");   // read from the login session
        Long joao = Long.valueOf("42");
        System.out.println("Rita sees her order: " + OrderAccess.canView(ritasOrder, rita));
        System.out.println("Another customer sees Rita's order: " + OrderAccess.canView(ritasOrder, joao));
        System.out.println("Visitor sees Rita's order: " + OrderAccess.canView(ritasOrder, null));

        Stock stock = new Stock();
        stock.receive("MUG", 3);
        System.out.println("Mugs: " + stock.available("MUG"));
        System.out.println("Caps: " + stock.available("CAP"));
        System.out.println("Mugs low (alert at 5): " + stock.isLow("MUG", 5));
        System.out.println("Mugs low (no alert): " + stock.isLow("MUG", null));

        Wishlist wishlist = new Wishlist();
        wishlist.add(10);
        wishlist.add(3);
        wishlist.add(7);
        wishlist.removeProduct(3);
        System.out.println("Wishlist: " + wishlist.productIds());
    }
}
