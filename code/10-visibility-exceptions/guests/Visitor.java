// @run
package guests;

import cloakroom.Locker;

/** A visitor of the Mensa: uses Locker from another package, without being a subclass. */
public class Visitor {
    public static void main(String[] args) {
        Locker locker = new Locker(17, 4711, "Itten");
        System.out.println(Locker.HALL);        // public
        System.out.println(locker.open(4711));  // public
        // locker.owner, locker.number and locker.code do not compile here
    }
}
