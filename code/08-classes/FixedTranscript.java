/** An immutable transcript: final class, private final fields, defensive copies. */
public final class FixedTranscript {
    // region fixed
    private final String name;
    private final int[] grades;

    public FixedTranscript(String newName,
                           int[] newGrades) {
        name = newName;
        grades = newGrades.clone();
    }

    public String getName() {
        return name;
    }

    public int[] getGrades() {
        return grades.clone();
    }
    // endregion
}
