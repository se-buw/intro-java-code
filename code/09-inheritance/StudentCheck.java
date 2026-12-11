// @run
// @expect-exception
/** Creating a student checks the matriculation number first. */
public class StudentCheck {
    public static void main(String[] args) {
        // region check
        Student gunta = new Student("Gunta Stölzl", 1897, 1942);
        System.out.println(gunta);
        Student max = new Student("Max Bill", 1908, -2705);
        System.out.println(max);
        // endregion
    }
}
