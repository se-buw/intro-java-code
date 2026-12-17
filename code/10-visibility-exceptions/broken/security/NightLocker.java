package security;

import cloakroom.Locker;

/** A locker that opens only at night, in another package: which inherited members can it use? */
public class NightLocker extends Locker {
    public NightLocker() {
        super(1, 1111, "Klee");
    }

    // region check
    void check(Locker other, NightLocker neighbour) {
        int n = number;
        String a = owner;
        String b = neighbour.owner;
        String c = other.owner;
    }
    // endregion
}
