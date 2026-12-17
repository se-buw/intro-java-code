import java.util.ArrayList;

/** Assigns a new list to a final variable. */
public class FinalAssign {
    public static void main(String[] args) {
        final ArrayList<String> hooks = new ArrayList<>();
        hooks = new ArrayList<>();
    }
}
