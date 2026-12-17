// @run
import java.util.ArrayList;

/** A final variable cannot be reassigned, but the list it refers to can change. */
public class FinalHooks {
    public static void main(String[] args) {
        // region main
        final ArrayList<String> hooks = new ArrayList<>();
        hooks.add("grey coat");
        hooks.add("red scarf");
        System.out.println(hooks);
        // hooks = new ArrayList<>();  // error
        // endregion
    }
}
