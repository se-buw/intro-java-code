/** Uses an item of an untyped cloakroom without a cast. */
public class NoCast {
    public static void main(String[] args) {
        ObjectCloakroom cloakroom = new ObjectCloakroom();
        int ticket = cloakroom.checkIn("red scarf");
        String scarf = cloakroom.pickUp(ticket);
    }
}
