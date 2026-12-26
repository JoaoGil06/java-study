package shop;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SalesReport {

    // Step 2
    public static Map<String, Integer> unitsPerSku(List<OrderLine> lines) {
        if(lines == null) {
            throw new IllegalArgumentException("Lines are required");
        }
        HashMap<String, Integer> mapOfUnitsPerSku = new HashMap<>();

        for(OrderLine line : lines) {
            Integer previousQuantity = mapOfUnitsPerSku.getOrDefault(line.sku(), 0);
            mapOfUnitsPerSku.put(line.sku(), previousQuantity + line.quantity());
        }

        return mapOfUnitsPerSku;
    }
}
