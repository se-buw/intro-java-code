// @run
/** The toString method inherited from Object. */
public class ObjectToString {
    public static void main(String[] args) {
        // region main
        PlainPerson josef = new PlainPerson("Josef Albers", 1888);
        System.out.println(josef);
        String expected = josef.getClass().getName() + "@"
                + Integer.toHexString(josef.hashCode());
        System.out.println(josef.toString().equals(expected));
        System.out.println(("" + josef).equals(expected));
        // endregion
    }
}

/** Person without its toString method. */
class PlainPerson {
    private final String name;
    private final int birthYear;

    PlainPerson(String name, int birthYear) {
        this.name = name;
        this.birthYear = birthYear;
    }
}
