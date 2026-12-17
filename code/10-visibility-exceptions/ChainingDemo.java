// @run
/** Wraps a low-level exception into a more meaningful one, and rethrows it after logging. */
public class ChainingDemo {
    // region wrap
    static int parseTicket(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Not a ticket: " + text, ex);
        }
    }
    // endregion

    // region rethrow
    static int logged(String text) {
        try {
            return parseTicket(text);
        } catch (IllegalArgumentException ex) {
            System.out.println("log: " + ex.getMessage());
            throw ex;
        }
    }
    // endregion

    public static void main(String[] args) {
        try {
            logged("abc");
        } catch (IllegalArgumentException ex) {
            System.out.println("caught: " + ex.getMessage());
            System.out.println("cause:  " + ex.getCause());
        }
    }
}
