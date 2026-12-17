// @run
/** try-with-resources closes the resources in reverse order, also after an exception. */
public class ResourceDemo {
    // region lecture
    static void lecture(boolean fail) {
        try (Device _ = new Device("projector");
             Device _ = new Device("microphone")) {
            System.out.println("lecture running");
            if (fail) {
                throw new IllegalStateException();
            }
        }
    }
    // endregion

    public static void main(String[] args) {
        lecture(false);
        try {
            lecture(true);
        } catch (IllegalStateException ex) {
            System.out.println("caught: " + ex);
        }
    }
}
