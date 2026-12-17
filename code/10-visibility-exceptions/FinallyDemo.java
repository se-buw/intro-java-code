// @run
/** The finally block runs whether or not an exception occurs. */
public class FinallyDemo {
    // region serve
    static void serve(Cloakroom<String> room, String text) {
        try {
            System.out.println("try: " + room.pickUp(Integer.parseInt(text)));
        } catch (NumberFormatException ex) {
            System.out.println("catch: not a ticket");
        } finally {
            System.out.println("finally: next guest");
        }
        System.out.println("after try");
    }
    // endregion

    public static void main(String[] args) {
        // region main
        Cloakroom<String> room = new Cloakroom<>();
        room.checkIn("grey coat");
        serve(room, "1");
        serve(room, "abc");
        try {
            serve(room, "1");
        } catch (IllegalArgumentException ex) {
            System.out.println("main: " + ex.getMessage());
        }
        // endregion
    }
}
