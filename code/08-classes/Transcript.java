/** The grades of a student, with private fields and no setters; the getter leaks the array. */
public class Transcript {
    // region transcript
    private String name;
    private int[] grades;  // 1 (best) to 5

    public Transcript(String newName,
                      int[] newGrades) {
        name = newName;
        grades = newGrades;
    }

    public String getName() {
        return name;
    }

    public int[] getGrades() {
        return grades;
    }
    // endregion
}
