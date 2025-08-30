package bus;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;


public class ReservationSystem {
private static final Scanner SC = new Scanner(System.in);


public static void main(String[] args) {
InMemoryDatabase db = new InMemoryDatabase();
Seed.sample(db); // add seed data
ServiceLayer services = new ServiceLayer(db);
new ConsoleUI(services).run();
}
}