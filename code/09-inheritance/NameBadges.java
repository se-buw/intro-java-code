// @run
/** Name badges: badge() is declared only in Person, but which role() does it call? */
public class NameBadges {
    public static void main(String[] args) {
        // region demo
        Person[] guests = {
                new Student("Anni Albers", 1899, 2201),
                new Lecturer("Paul Klee", 1879,
                        "bookbinding"),
                new Person("Josef Albers", 1888)};
        for (Person p : guests) {
            System.out.println(p.badge());
        }
        // endregion
    }
}
