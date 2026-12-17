// @run
// @expect-exception
/** Checks in the wrong thing in an ObjectCloakroom and casts it back to a String. */
public class TicketMixUp {
    public static void main(String[] args) {
        // region main
        ObjectCloakroom room = new ObjectCloakroom();
        int ticket = room.checkIn("red scarf");
        room.checkIn(ticket);
        String item = (String) room.pickUp(2);
        System.out.println(item);
        // endregion
    }
}
