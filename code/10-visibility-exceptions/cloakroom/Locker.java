// A locker in the Mensa cloakroom: one field for each visibility level.
// region fields
package cloakroom;

public class Locker {
    private int code;                                  // private
    final int number;                                  // no access modifier
    protected String owner;                            // protected
    public static final String HALL = "Mensa am Park"; // public
    // endregion

    public Locker(int number, int code, String owner) {
        this.number = number;
        this.code = code;
        this.owner = owner;
    }

    // region open
    public boolean open(int attempt) {
        return attempt == code;
    }

    protected String label() {
        return "Locker " + number;
    }
    // endregion
}
