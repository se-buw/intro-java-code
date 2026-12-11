/** A variant of Student whose equals takes a Student: @Override catches it. */
public class WrongOverride extends Student {
    public WrongOverride(String name, int birthYear, int number) {
        super(name, birthYear, number);
    }

    // region equals
    @Override
    public boolean equals(Student other) {
        return getMatriculationNumber() == other.getMatriculationNumber();
    }
    // endregion
}
