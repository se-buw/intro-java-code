// @run
/** Pattern matching for instanceof: who gets the key to a workshop? */
public class WorkshopKey {
    public static void main(String[] args) {
        System.out.println(keyFor(new Lecturer("Paul Klee", 1879,
                "bookbinding"), "bookbinding"));
        System.out.println(keyFor(new Lecturer("Johannes Itten",
                1888, "Vorkurs"), "bookbinding"));
        System.out.println(keyFor(new Student("Anni Albers",
                1899, 2201), "weaving"));
    }

    // region key
    public static String keyFor(Person p, String workshop) {
        if (p instanceof Lecturer l && l.getCourse().equals(workshop)) {
            return l.getName() + " gets the key";
        }
        if (p instanceof Student s) {
            return "no. " + s.getMatriculationNumber() + ": ask the master";
        }
        return p.getName() + ": no key";
    }
    // endregion
}
