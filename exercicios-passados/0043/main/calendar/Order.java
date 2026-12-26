package calendar;

import java.time.Instant;

public record Order(String id, Instant placedAt) {
}
