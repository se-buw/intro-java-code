// @expect-exception
import java.util.Scanner;

/** Scenario 2: a console menu for a cloakroom, without any error handling. */
public class CloakroomAppCrash {
    public static void main(String[] args) {
        Cloakroom<String> room = new Cloakroom<>();
        Scanner in = new Scanner(System.in);
        int choice = 0;
        // region loop
        while (choice != 3) {
            System.out.print("Choice [1-3]: ");
            choice = in.nextInt();
            if (choice == 1) {
                System.out.println(room.checkIn(in.next()));
            } else if (choice == 2) {
                System.out.println(room.pickUp(in.nextInt()));
            }
        }
        // endregion
    }
}
