/** A student: a person with a matriculation number. */
// region head
public class Student extends Person {
    private final int matriculationNumber;
    // endregion

    // region ctor
    public Student(String name, int birthYear, int number) {
        if (number <= 0) {
            throw new IllegalArgumentException("number " + number);
        }
        super(name, birthYear);
        this.matriculationNumber = number;
    }
    // endregion

    // region getter
    public int getMatriculationNumber() {
        return matriculationNumber;
    }
    // endregion

    // region role
    @Override
    protected String role() {
        return "student";
    }
    // endregion

    // region tostring
    @Override
    public String toString() {
        return super.toString()
                + ", student no. " + matriculationNumber;
    }
    // endregion

    // region equals
    @Override
    public boolean equals(Object other) {
        return other instanceof Student s
                && matriculationNumber == s.matriculationNumber;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(matriculationNumber);
    }
    // endregion

    // region greet
    public void greet(Student other) {
        System.out.println(getName()
                + ": hi, fellow student!");
    }
    // endregion
}
