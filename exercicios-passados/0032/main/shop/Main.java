package shop;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        SkuMap units = new SkuMap(4);
        System.out.println("Bucket of MUG: " + units.bucketOf("MUG"));
        units.put("MUG", 10);
        units.put("SOCKS", 7);
        System.out.println("Old value: " + units.put("MUG", 25));
        System.out.println("MUG: " + units.get("MUG"));
        System.out.println("SOCKS: " + units.get("SOCKS"));
        System.out.println("HAT: " + units.get("HAT"));
        System.out.println("Size: " + units.size());

        Map<Variant, Integer> stock = new HashMap<>();
        stock.put(new Variant("TSHIRT", "M", "T-shirt M"), 12);
        System.out.println("T-shirt M: " + stock.get(new Variant("TSHIRT", "M", "Medium T-shirt")));
    }
}
