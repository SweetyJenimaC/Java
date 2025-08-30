package bus;

class Seed {
public static void sample(InMemoryDatabase db) {
ServiceLayer s = new ServiceLayer(db);
Bus b1 = s.addBus("KA-01-AA-1111", BusType.VOLVO, 40);
Bus b2 = s.addBus("MH-02-BB-2222", BusType.SEATER, 30);
Route r1 = s.addRoute("Bangalore", "Mysore", 150);
Route r2 = s.addRoute("Mumbai", "Pune", 150);
Route r3 = s.addRoute("Chennai", "Bangalore", 350);


LocalDate today = LocalDate.now();
s.scheduleTrip(b1.getId(), r1.getId(), LocalDateTime.of(today.plusDays(1), LocalTime.of(9, 0)), 299.0);
s.scheduleTrip(b1.getId(), r1.getId(), LocalDateTime.of(today.plusDays(1), LocalTime.of(18, 0)), 349.0);
s.scheduleTrip(b2.getId(), r2.getId(), LocalDateTime.of(today.plusDays(2), LocalTime.of(7, 30)), 249.0);
s.scheduleTrip(b2.getId(), r3.getId(), LocalDateTime.of(today.plusDays(3), LocalTime.of(22, 15)), 699.0);
}
}