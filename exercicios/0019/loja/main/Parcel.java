import java.math.BigDecimal;
import java.math.RoundingMode;

public record Parcel(String id, BigDecimal weightKg) {

    public Parcel {
        if(id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Parcel id is required");
        }

        if(weightKg == null) {
            throw new IllegalArgumentException("Weight must be positive");
        }

        weightKg = weightKg.setScale(3, RoundingMode.HALF_UP);

        if(weightKg.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Weight must be positive");
        }
    }
}
