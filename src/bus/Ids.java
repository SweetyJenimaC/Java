package bus;

class Ids {
static String newId(String prefix) {
return prefix + "-" + UUID.randomUUID().toString().substring(0, 8);
}
}


enum BusType { SEATER, SLEEPER, SEMI_SLEEPER, VOLVO, MINI }


enum BookingStatus { CONFIRMED, CANCELLED }


class Bus {
private final String id;
private String registrationNumber;
private BusType type;
private int seats;


public Bus(String registrationNumber, BusType type, int seats) {
this.id = Ids.newId("BUS");
this.registrationNumber = Objects.requireNonNull(registrationNumber);
this.type = Objects.requireNonNull(type);
if (seats <= 0) throw new IllegalArgumentException("seats must be > 0");
this.seats = seats;
}


public String getId() { return id; }
public String getRegistrationNumber() { return registrationNumber; }
public BusType getType() { return type; }
public int getSeats() { return seats; }


@Override public String toString() {
return String.format("%s | %s | %s | seats=%d", id, registrationNumber, type, seats);
}
}
