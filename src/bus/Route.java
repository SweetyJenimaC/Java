package bus;

class Route {
private final String id;
private String source;
private String destination;
private int distanceKm;


public Route(String source, String destination, int distanceKm) {
this.id = Ids.newId("RTE");
this.source = capitalize(Objects.requireNonNull(source));
this.destination = capitalize(Objects.requireNonNull(destination));
if (distanceKm <= 0) throw new IllegalArgumentException("distance must be > 0");
this.distanceKm = distanceKm;
}


private static String capitalize(String s) {
String t = s.trim();
if (t.isEmpty()) return t;
return t.substring(0,1).toUpperCase() + t.substring(1).toLowerCase();
}


public String getId() { return id; }
public String getSource() { return source; }
public String getDestination() { return destination; }
public int getDistanceKm() { return distanceKm; }


@Override public String toString() {
return String.format("%s | %s → %s (%dkm)", id, source, destination, distanceKm);
}
}