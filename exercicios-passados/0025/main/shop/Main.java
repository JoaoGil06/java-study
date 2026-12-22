package shop;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {
        CartSessions sessions = new CartSessions();
        sessions.open("rita-1").addItem(new BigDecimal("19.90"));
        sessions.open("joao-7").addItem(new BigDecimal("5.00"));
        System.out.println("Open: " + sessions.activeCount());

        sessions.close("rita-1");
        System.out.println("After Rita's logout: " + sessions.activeCount());
        System.out.println("Rita again: " + sessions.open("rita-1"));

        RecentlyViewed viewed = new RecentlyViewed(3);
        viewed.view("TSHIRT-M");
        viewed.view("MUG");
        viewed.view("CAP");
        viewed.view("SOCKS");
        viewed.view("MUG");
        System.out.println("Recently viewed: " + viewed.codes());
    }
}
