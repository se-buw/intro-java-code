// @run
/** An exception travels up the call stack until a method catches it. */
public class Propagate {
    // region methods
    static void serve(Cloakroom<String> room, int ticket) {
        System.out.println("serve: ticket " + ticket);
        String item = room.pickUp(ticket);
        System.out.println("serve: here is your " + item);
    }

    public static void main(String[] args) {
        Cloakroom<String> room = new Cloakroom<>();
        room.checkIn("grey coat");
        try {
            serve(room, 1);
            serve(room, 2);
        } catch (IllegalArgumentException ex) {
            System.out.println("main: " + ex.getMessage());
        }
    }
    // endregion
}
