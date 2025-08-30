package bus;

class Passenger {
private final String id;
private String name;
private String phone;


public Passenger(String name, String phone) {
this.id = Ids.newId("PSG");
this.name = name.trim();
this.phone = phone.trim();
}


public String getId() { return id; }
public String getName() { return name; }
public String getPhone() { return phone; }


@Override public String toString() { return id + " | " + name + " | " + phone; }
}
