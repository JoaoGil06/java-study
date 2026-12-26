void main() {
    Instant placedAt = Instant.parse("2026-07-31T23:30:00Z");
    ZoneId zone = ZoneId.systemDefault();    // the zone of this computer

    IO.println("Zone: " + zone);
    IO.println("Day of the order: " + placedAt.atZone(zone).toLocalDate());
}
