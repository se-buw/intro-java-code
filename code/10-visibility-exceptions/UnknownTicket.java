// @run
// @expect-exception
/** Picks up an unknown ticket from an ObjectCloakroom: the accidental exception of the first version. */
public class UnknownTicket {
    public static void main(String[] args) {
        // region main
        ObjectCloakroom room = new ObjectCloakroom();
        room.checkIn("coat");
        room.checkIn("scarf");
        room.pickUp(3);
        // endregion
    }
}
