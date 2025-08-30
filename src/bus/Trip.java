package bus;

class Trip {
private final String id;
private final String busId;
private final String routeId;
private final LocalDateTime departure;
private final double baseFare;
private final int totalSeats;


// occupied seats
private final Set<Integer> bookedSeatNumbers = new HashSet<>();


public Trip(String busId, String routeId, LocalDateTime departure, double baseFare, int totalSeats) {
this.id = Ids.newId("TRP");
this.busId = Objects.requireNonNull(busId);
this.routeId = Objects.requireNonNull(routeId);
this.departure = Objects.requireNonNull(departure);
if (baseFare < 0) throw new IllegalArgumentException("fare must be >= 0");
this.baseFare = baseFare;
this.totalSeats = totalSeats;
}


public String getId() { return id; }
public String getBusId() { return busId; }
public String getRouteId() { return routeId; }
public LocalDateTime getDeparture() { return departure; }
public double getBaseFare() { return baseFare; }
public int getTotalSeats() { return totalSeats; }


public boolean isSeatAvailable(int seat) {
return seat >= 1 && seat <= totalSeats && !bookedSeatNumbers.contains(seat);
}


public Set<Integer> getBookedSeatNumbers() { return Collections.unmodifiableSet(bookedSeatNumbers); }


public void markSeatsBooked(Collection<Integer> seats) {
for (int s : seats) {
if (!isSeatAvailable(s)) throw new IllegalStateException("Seat not available: " + s);
}
bookedSeatNumbers.addAll(seats);
}


public void unmarkSeats(Collection<Integer> seats) {
bookedSeatNumbers.removeAll(seats);
}


@Override public String toString() {
DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
return String.format("%s | bus=%s | route=%s | depart=%s | fare=%.2f | seats %d/%d free",
id, busId, routeId, departure.format(f), baseFare, (totalSeats - bookedSeatNumbers.size()), totalSeats);
}
}