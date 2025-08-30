package bus;

class Booking {
private final String id;
private final String tripId;
private final String passengerId;
private final List<Integer> seatNumbers;
private BookingStatus status;
private final LocalDateTime createdAt = LocalDateTime.now();


public Booking(String tripId, String passengerId, List<Integer> seatNumbers) {
this.id = Ids.newId("BKG");
this.tripId = tripId;
this.passengerId = passengerId;
this.seatNumbers = new ArrayList<>(seatNumbers);
this.status = BookingStatus.CONFIRMED;
}


public String getId() { return id; }
public String getTripId() { return tripId; }
public String getPassengerId() { return passengerId; }
public List<Integer> getSeatNumbers() { return Collections.unmodifiableList(seatNumbers); }
public BookingStatus getStatus() { return status; }
public void setStatus(BookingStatus status) { this.status = status; }
public LocalDateTime getCreatedAt() { return createdAt; }


@Override public String toString() {
DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
return String.format("%s | trip=%s | passenger=%s | seats=%s | %s | at=%s",
id, tripId, passengerId, seatNumbers, status, createdAt.format(f));
}
}