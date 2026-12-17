/** Catches the general exception before the specific one. */
public class CatchOrder {
    public static void main(String[] args) {
        // region try
        try {
            Integer.parseInt("abc");
        } catch (RuntimeException ex) {
            System.out.println("general");
        } catch (NumberFormatException ex) {
            System.out.println("specific");
        }
        // endregion
    }
}
