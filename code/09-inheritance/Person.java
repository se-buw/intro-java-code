/** A person at the Bauhaus: the superclass of Student and Lecturer. */
public class Person {
    // region fields
    private final String name;
    private final int birthYear;

    public Person(String name, int birthYear) {
        this.name = name;
        this.birthYear = birthYear;
    }
    // endregion

    // region methods
    public final String getName() {
        return name;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public int ageIn(int year) {
        return year - birthYear;
    }
    // endregion

    // region role
    protected String role() {
        return "guest";
    }
    // endregion

    // region badge
    public String badge() {
        return getName() + " | " + role();
    }
    // endregion

    // region greet
    public void greet(Person other) {
        System.out.println(getName()
                + ": hello");
    }
    // endregion

    // region tostring
    @Override
    public String toString() {
        return name + " (*" + birthYear + ")";
    }
    // endregion
}
