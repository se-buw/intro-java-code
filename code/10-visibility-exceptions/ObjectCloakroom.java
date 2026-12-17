import java.util.ArrayList;

/** A first cloakroom: takes any Object and hands out ticket numbers. */
public class ObjectCloakroom {
    // region room
    private final ArrayList<Object> hooks = new ArrayList<>();

    public int checkIn(Object item) {
        hooks.add(item);
        return hooks.size();          // tickets start at 1
    }

    public Object pickUp(int ticket) {
        return hooks.set(ticket - 1, null);
    }
    // endregion
}
