// @run
/** Upcast and downcast, and the old form of instanceof followed by a cast. */
public class Downcast {
    public static void main(String[] args) {
        // region casts
        Person p = new Student("Anni Albers", 1899, 2201); // implicit (upcast)
        Student s = (Student) p;                           // explicit (downcast)
        // endregion
        System.out.println(s.getMatriculationNumber());

        // region old
        if (p instanceof Student) {
            System.out.println(((Student) p).getMatriculationNumber());
        }
        // endregion
    }
}
