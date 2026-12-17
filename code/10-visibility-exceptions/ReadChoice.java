// @expect-exception
import java.util.Scanner;

/** Scenario 1: reads a menu choice, but the user types text. */
public class ReadChoice {
    public static void main(String[] args) {
        // region main
        Scanner in = new Scanner(System.in);
        System.out.print("Choice [1-3]: ");
        int choice = in.nextInt();
        System.out.println("You chose " + choice);
        // endregion
    }
}
