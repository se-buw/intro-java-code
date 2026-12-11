import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/** A waiting list for the places in the pottery workshop. */
public class WaitingList {
    public static void main(String[] args) {
        // region main
        Scanner input = new Scanner(System.in);
        List<String> waiting = new ArrayList<>();
        System.out.print("Names and commands: ");
        while (input.hasNext()) {
            String word = input.next();
            if (word.equals("next")) {          // a place is free
                System.out.println("admitted: " + waiting.remove(0));
            } else if (word.startsWith("-")) {  // gives up
                waiting.remove(word.substring(1));
            } else {
                waiting.add(word);
            }
        }
        System.out.println("still waiting: " + waiting);
        // endregion
    }
}
