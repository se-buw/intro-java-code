// @run
// @expect-exception
/** Picks up the same ticket twice from an ObjectCloakroom: the second time there is only null. */
public class PickUpTwice {
    public static void main(String[] args) {
        // region main
        ObjectCloakroom room = new ObjectCloakroom();
        int ticket = room.checkIn("grey coat");
        String coat = (String) room.pickUp(ticket);
        System.out.println(coat.toUpperCase());
        String again = (String) room.pickUp(ticket);
        System.out.println(again.toUpperCase());
        // endregion
    }
}
