// @run
// @expect-exception
/** A downcast that fails at runtime. */
public class CastFail {
    public static void main(String[] args) {
        // region main
        Person p = new Lecturer("Johannes Itten", 1888,
                "Vorkurs");
        System.out.println(p.getName());
        Student s = (Student) p;
        System.out.println(s.getMatriculationNumber());
        // endregion
    }
}
