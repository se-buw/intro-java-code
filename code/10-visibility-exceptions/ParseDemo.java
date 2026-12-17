// @run
/** Parses commands of the cloakroom app like "2 7" (pick up ticket 7): several exceptions, one handler. */
public class ParseDemo {
    // region ticket
    static int ticketOf(String command) {
        try {
            String[] parts = command.split(" ");
            return Integer.parseInt(parts[1]);
        } catch (NumberFormatException
                | ArrayIndexOutOfBoundsException ex) {
            System.out.println("Bad command: " + ex.getMessage());
            return -1;
        }
    }
    // endregion

    // region unnamed
    static int choiceOrZero(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException _) {
            return 0;
        }
    }
    // endregion

    public static void main(String[] args) {
        System.out.println(ticketOf("2 7"));
        System.out.println(ticketOf("2 abc"));
        System.out.println(ticketOf("2"));
    }
}
