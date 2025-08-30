package bus;

class InMemoryDatabase {
final Map<String, Bus> buses = new LinkedHashMap<>();
final Map<String, Route> routes = new LinkedHashMap<>();
final Map<String, Trip> trips = new LinkedHashMap<>();
final Map<String, Passenger> passengers = new LinkedHashMap<>();
final Map<String, Booking> bookings = new LinkedHashMap<>();
}