import java.util.ArrayList;

/** A cloakroom for items of type E: check in an item, get a ticket, pick it up again. */
// region core
public class Cloakroom<E> {
    private final ArrayList<E> hooks =
            new ArrayList<>();
    public int checkIn(E item) {
        hooks.add(item);
        return hooks.size();
    }
    // endregion

    // region holds
    public boolean holds(int ticket) {
        return ticket >= 1 && ticket <= hooks.size()
                && hooks.get(ticket - 1) != null;
    }
    // endregion

    // region pickup
    public E pickUp(int ticket) {
        if (!holds(ticket)) {
            throw new IllegalArgumentException("No item for ticket " + ticket);
        }
        return hooks.set(ticket - 1, null);
    }
    // endregion

    public int count() {
        int count = 0;
        for (E item : hooks) {
            if (item != null) {
                count++;
            }
        }
        return count;
    }

    @Override
    public String toString() {
        ArrayList<String> entries = new ArrayList<>();
        for (int i = 0; i < hooks.size(); i++) {
            if (hooks.get(i) != null) {
                entries.add((i + 1) + ": " + hooks.get(i));
            }
        }
        return entries.toString();
    }
}
