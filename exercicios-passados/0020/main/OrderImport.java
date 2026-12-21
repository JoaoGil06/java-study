import java.math.BigDecimal;

public class OrderImport {

    private OrderImport() {
    }

    public static BigDecimal total(String[] rows) {
        if (rows == null) {
            throw new IllegalArgumentException("Rows are required");
        }
        BigDecimal total = BigDecimal.ZERO.setScale(2);
        for (int i = 0; i < rows.length; i++) {
            total = total.add(lineTotal(rows[i], i + 1));
        }
        return total;
    }

    private static BigDecimal lineTotal(String row, int rowNumber) {
        String[] fields = row.strip().split(";");
        if (fields.length != 3) {
            throw invalidRow(row, rowNumber);
        }
        try {
            int quantity = Integer.parseInt(fields[1].strip());
            BigDecimal price = new BigDecimal(fields[2].strip());
            if (quantity < 1 || price.signum() < 0) {
                throw invalidRow(row, rowNumber);
            }
            return price.multiply(BigDecimal.valueOf(quantity)).setScale(2);
        } catch (NumberFormatException e) {
            throw invalidRow(row, rowNumber);
        }
    }

    private static IllegalArgumentException invalidRow(String row, int rowNumber) {
        return new IllegalArgumentException("Invalid row " + rowNumber + ": " + row.strip());
    }
}
