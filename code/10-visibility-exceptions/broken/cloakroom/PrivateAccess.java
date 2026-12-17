package cloakroom;

/** Reads a private field from another class of the same package. */
public class PrivateAccess {
    public static void main(String[] args) {
        Locker locker = new Locker(17, 4711, "Itten");
        System.out.println(locker.code);
    }
}
