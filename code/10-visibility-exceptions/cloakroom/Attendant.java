// @run
package cloakroom;

/** Works in the cloakroom: uses the members of Locker from the same package. */
public class Attendant {
    public static void main(String[] args) {
        // region main
        SmartLocker locker = new SmartLocker(17, 4711, "Itten");
        System.out.println(locker.number);
        System.out.println(locker.owner);
        System.out.println(Locker.HALL);
        System.out.println(locker.open(1234));
        System.out.println(locker.label());
        // endregion
    }
}
