int free = 2;

class Connection implements AutoCloseable {
    void save(String orderId) {
        if (orderId.isEmpty()) {
            throw new IllegalArgumentException("Order without id");
        }
        IO.println("Saved " + orderId);
    }

    @Override
    public void close() {
        free++;
    }
}

Connection open() {
    if (free == 0) {
        throw new IllegalStateException("No free connections");
    }
    free--;
    return new Connection();
}

void saveOrder(String orderId) {
    try(Connection connection = open()){
            connection.save(orderId);

        }
}

void main() {
    for (String orderId : List.of("A-1", "", "", "A-4")) {
        try {
            saveOrder(orderId);
        } catch (RuntimeException e) {
            IO.println("Failed: " + e.getMessage());
        }
    }
}
