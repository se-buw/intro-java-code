package cloakroom;

/** A locker with a display: overrides label() and makes it more visible. */
public class SmartLocker extends Locker {
    public SmartLocker(int number, int code, String owner) {
        super(number, code, owner);
    }

    // region label
    @Override
    public String label() {
        return super.label() + " of " + owner;
    }
    // endregion
}
