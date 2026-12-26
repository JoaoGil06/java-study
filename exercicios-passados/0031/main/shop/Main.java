package shop;

import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        List<String> emails = List.of("rita@shop.pt", "joao@shop.pt", "rita@shop.pt");
        System.out.println("Send to: " + Newsletter.uniqueEmails(emails));

        Map<String, Integer> units = SalesReport.unitsPerSku(List.of(
                new OrderLine("MUG", 2), new OrderLine("CAP", 1), new OrderLine("MUG", 3)));
        System.out.println("MUG sold: " + units.get("MUG"));
        System.out.println("CAP sold: " + units.get("CAP"));

        Stock stock = new Stock();
        stock.receive("MUG", 10);
        stock.receive("MUG", 5);
        stock.receive("SOCKS", 0);
        System.out.println("MUG in stock: " + stock.available("MUG"));
        System.out.println("SOCKS in stock: " + stock.available("SOCKS"));
    }
}
