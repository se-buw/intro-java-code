package cloakroom;

/** Weakens the visibility of an inherited public method. */
public class WeakerAccess extends Locker {
    public WeakerAccess() {
        super(1, 1111, "Klee");
    }

    @Override
    boolean open(int attempt) {
        return true;
    }
}
