package shop;

public class Main {
    public static void main(String[] args) {
        Cart cart = new Cart();
        cart.add(new OrderLine("MUG", 2));
        cart.add(new OrderLine("MUG", 1));
        cart.add(new OrderLine("CAP", 1));
        System.out.println("Lines removed: " + cart.removeSku("MUG"));
        System.out.println("Lines left: " + cart.lines().size());

        Stock stock = new Stock();
        stock.set("MUG", 0);
        stock.set("CAP", 4);
        stock.set("SOCKS", 0);
        System.out.println("Sold out: " + stock.removeSoldOut());
        System.out.println("In stock: " + stock.units());
    }
}
