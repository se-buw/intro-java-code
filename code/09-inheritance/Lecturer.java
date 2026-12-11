/** A lecturer: a person who teaches a course. */
public class Lecturer extends Person {
    // region class
    private final String course;

    public Lecturer(String name, int birthYear,
                    String course) {
        super(name, birthYear);
        this.course = course;
    }

    public String getCourse() {
        return course;
    }

    @Override
    public String toString() {
        return super.toString() + ", teaches " + course;
    }
    // endregion

    // region role
    @Override
    protected String role() {
        return "teaches " + course;
    }
    // endregion

    // region greet
    public void greet(Person other) {
        System.out.println(getName()
                + ": welcome!");
    }
    // endregion
}
