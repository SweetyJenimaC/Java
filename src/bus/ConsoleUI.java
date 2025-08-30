package bus;

class ConsoleUI {
private void bookingsByPassenger() {
println("\n-- Bookings by Passenger --");
String name = read("Passenger name: ");
String phone = read("Phone: ");
Passenger p = s.ensurePassenger(name, phone);
List<Booking> list = s.listBookingsForPassenger(p.getId());
if (list.isEmpty()) println("No bookings.");
for (Booking b : list) println(prettyBooking(b));
}


private void bookingsByTrip() {
println("\n-- Bookings for Trip --");
listTrips();
String tripId = read("Enter Trip ID: ");
List<Booking> list = s.listBookingsForTrip(tripId);
if (list.isEmpty()) println("No bookings.");
for (Booking b : list) println(prettyBooking(b));
}


// ---------------- Helpers ----------------


private List<Integer> parseSeats(String csv) {
String[] parts = csv.split(",");
List<Integer> nums = new ArrayList<>();
for (String p : parts) {
String t = p.trim();
if (t.isEmpty()) continue;
nums.add(Integer.parseInt(t));
}
// dedupe & sort
Set<Integer> set = new TreeSet<>(nums);
return new ArrayList<>(set);
}


private void renderSeatMap(Trip t) {
int total = t.getTotalSeats();
Set<Integer> booked = t.getBookedSeatNumbers();
println("\nTrip: " + describeTrip(t));
println("Seat Map (X = booked, _ = free)\n");
int cols = 4; // 2x2 layout per row
for (int i = 1; i <= total; i++) {
boolean isBooked = booked.contains(i);
String cell = String.format("%2d%s ", i, isBooked ? "X" : "_");
System.out.print(cell);
if (i % cols == 2) System.out.print(" "); // aisle
if (i % cols == 0) System.out.println();
}
if (total % cols != 0) System.out.println();
println("");
}


private String describeTrip(Trip t) {
Route r = s.getRoute(t.getRouteId()).orElse(null);
Bus b = s.getBus(t.getBusId()).orElse(null);
String routeStr = (r==null? t.getRouteId() : r.getSource()+"→"+r.getDestination());
String busStr = (b==null? t.getBusId() : b.getRegistrationNumber()+"/"+b.getType());
String depart = t.getDeparture().format(dtFmt);
return String.format("%s | %-18s | %-18s | fare=%.2f | free=%d/%d",
t.getId(), routeStr, busStr, t.getBaseFare(),
(t.getTotalSeats() - t.getBookedSeatNumbers().size()), t.getTotalSeats());
}


private String prettyBooking(Booking b) {
Trip t = s.getTrip(b.getTripId()).orElse(null);
Passenger p = s.getPassenger(b.getPassengerId()).orElse(null);
String tStr = (t==null? b.getTripId() : describeTrip(t));
String pStr = (p==null? b.getPassengerId() : p.getName()+" ("+p.getPhone()+")");
return String.format("%s\n Passenger: %s\n Trip: %s\n Seats: %s\n Status: %s\n",
b.getId(), pStr, tStr, b.getSeatNumbers(), b.getStatus());
}


private static void println(String s) { System.out.println(s); }
private static String read(String prompt) {
System.out.print(prompt);
return new Scanner(System.in).nextLine();
}
private static int readInt(String prompt) { return Integer.parseInt(read(prompt).trim()); }
private static double readDouble(String prompt) { return Double.parseDouble(read(prompt).trim()); }
}