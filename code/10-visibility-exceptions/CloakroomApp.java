import java.util.InputMismatchException;
import java.util.Scanner;

/** A console menu for a cloakroom that survives wrong input and unknown tickets. */
public class CloakroomApp {
    public static void main(String[] args) {
        Cloakroom<String> room = new Cloakroom<>();
        // region scanner
        Scanner in = new Scanner(System.in);
        try (in) {
        // endregion
            int choice = 0;
            while (choice != 3) {
                System.out.print("Choice [1-3]: ");
                // region handle
                try {
                    choice = in.nextInt();
                    if (choice == 1) {
                        System.out.println(room.checkIn(in.next()));
                    } else if (choice == 2) {
                        System.out.println(room.pickUp(in.nextInt()));
                    }
                } catch (InputMismatchException ex) {
                    System.out.println("Not a number: " + in.next());
                } catch (IllegalArgumentException ex) {
                    System.out.println(ex.getMessage());
                }
                // endregion
            }
        }
    }
}
