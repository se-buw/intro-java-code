// @run
/** Person parameters, variables and return values accept every subtype of Person. */
public class OlderOfTwo {
    // region oldest
    public static Person older(Person a, Person b) {
        return a.getBirthYear() <= b.getBirthYear() ? a : b;
    }
    // endregion

    public static void main(String[] args) {
        // region demo
        Person first = older(
                new Student("Marcel Breuer", 1902, 2017),
                new Lecturer("Johannes Itten", 1888, "Vorkurs"));
        System.out.println(first.getName());
        Person p = new Student("Anni Albers", 1899, 2201);
        System.out.println(p.getName() + ", " + p.ageIn(1923));
        // endregion
    }
}
