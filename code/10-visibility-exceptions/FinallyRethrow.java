// @run
/** An exception thrown in a catch block: finally still runs, then it propagates. */
public class FinallyRethrow {
    // region read
    static void readTicket(String text) {
        try {
            System.out.println("try: " + Integer.parseInt(text));
        } catch (NumberFormatException ex) {
            System.out.println("catch");
            throw new IllegalArgumentException(
                    "Not a ticket: " + text, ex);
        } finally {
            System.out.println("finally");
        }
        System.out.println("after try");
    }
    // endregion

    public static void main(String[] args) {
        try {
            readTicket("abc");
        } catch (IllegalArgumentException ex) {
            System.out.println("main: " + ex.getMessage());
        }
    }
}
