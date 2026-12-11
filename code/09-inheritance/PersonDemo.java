// @run
/** Uses inherited and own methods of Student and Lecturer. */
public class PersonDemo {
    public static void main(String[] args) {
        // region demo
        Student anni = new Student("Anni Albers", 1899,
                2201);
        Lecturer paul = new Lecturer("Paul Klee", 1879,
                "bookbinding");

        // inherited from Person
        System.out.println(anni.getName());
        System.out.println(anni.ageIn(1922));
        System.out.println(paul.getBirthYear());

        // declared in the subclasses
        System.out.println(anni.getMatriculationNumber());
        System.out.println(paul.getCourse());
        // endregion
    }
}
