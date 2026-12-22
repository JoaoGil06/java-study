package shop;

// customerId is null for a guest checkout (no account).
public record Order(Long id, Long customerId) {
}
