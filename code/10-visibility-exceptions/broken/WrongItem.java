/** The ticket mix-up with a Cloakroom<String>: the compiler refuses the int. */
public class WrongItem {
    public static void main(String[] args) {
        // region use
        Cloakroom<String> coats = new Cloakroom<>();
        int ticket = coats.checkIn("red scarf");
        String scarf = coats.pickUp(ticket);

        coats.checkIn(ticket); // not a String
        // endregion
    }
}
