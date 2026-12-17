// @run
package security;

import cloakroom.Locker;

/** A locker with an alarm: a subclass of Locker in another package. */
public class AlarmLocker extends Locker {
    public AlarmLocker() {
        super(1, 1111, "Klee");
    }

    public static void main(String[] args) {
        AlarmLocker locker = new AlarmLocker();
        System.out.println(locker.owner);       // protected, through an AlarmLocker: ok
        System.out.println(Locker.HALL);        // public
        System.out.println(locker.open(1111));  // public
        // locker.number (package-private) and locker.code (private) do not compile here
    }
}
