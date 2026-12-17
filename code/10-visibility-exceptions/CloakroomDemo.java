// @run
/** Uses Cloakroom with two different item types. */
public class CloakroomDemo {
    public static void main(String[] args) {
        // region main
        Cloakroom<String> coats = new Cloakroom<>();
        coats.checkIn("grey coat");
        int red = coats.checkIn("red scarf");
        String scarf = coats.pickUp(red);
        System.out.println(scarf + ", left " + coats);

        Cloakroom<Integer> bikes = new Cloakroom<>();  // frame numbers
        int ticket = bikes.checkIn(4711);
        bikes.checkIn(1919);
        int frame = bikes.pickUp(ticket);
        System.out.println(frame + ", left " + bikes.count());
        // endregion
    }
}
