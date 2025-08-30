package bus;

class ServiceLayer {
private final InMemoryDatabase db;


public ServiceLayer(InMemoryDatabase db) {
this.db = db;
}
//---- Bus ----
return p;
}


public Optional<Passenger> getPassenger(String id) { return Optional.ofNullable(db.passengers.get(id)); }


//---- Booking ----
public Booking bookSeats(String tripId, String passengerName, String phone, List<Integer> seatNumbers) {
Trip trip = db.trips.get(tripId);
if (trip == null) throw new NoSuchElementException("Trip not found");
if (seatNumbers.isEmpty()) throw new IllegalArgumentException("No seats selected");
//validate
for (int s : seatNumbers) {
if (!trip.isSeatAvailable(s)) {
throw new IllegalStateException("Seat not available: " + s);
}
}
trip.markSeatsBooked(seatNumbers);
Passenger passenger = ensurePassenger(passengerName, phone);
Booking booking = new Booking(tripId, passenger.getId(), seatNumbers);
db.bookings.put(booking.getId(), booking);
return booking;
}


public void cancelBooking(String bookingId) {
Booking b = db.bookings.get(bookingId);
if (b == null) throw new NoSuchElementException("Booking not found");
if (b.getStatus() == BookingStatus.CANCELLED) return;
Trip trip = db.trips.get(b.getTripId());
if (trip != null) trip.unmarkSeats(b.getSeatNumbers());
b.setStatus(BookingStatus.CANCELLED);
}


public Collection<Booking> listBookings() { return db.bookings.values(); }


public List<Booking> listBookingsForPassenger(String passengerId) {
List<Booking> res = new ArrayList<>();
for (Booking b : db.bookings.values()) {
if (b.getPassengerId().equals(passengerId)) res.add(b);
}
res.sort(Comparator.comparing(Booking::getCreatedAt).reversed());
return res;
}


public List<Booking> listBookingsForTrip(String tripId) {
List<Booking> res = new ArrayList<>();
for (Booking b : db.bookings.values()) {
if (b.getTripId().equals(tripId)) res.add(b);
}
res.sort(Comparator.comparing(Booking::getCreatedAt));
return res;
}
}