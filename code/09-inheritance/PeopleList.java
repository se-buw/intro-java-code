import java.util.List;

// @run
/** A list of persons: every element uses its own toString. */
public class PeopleList {
    public static void main(String[] args) {
        // region main
        List<Person> people = List.of(
                new Lecturer("Paul Klee", 1879, "bookbinding"),
                new Student("Anni Albers", 1899, 2201),
                new Student("Gunta Stölzl", 1897, 1942),
                new Person("Josef Albers", 1888));

        int totalAge = 0;
        for (Person p : people) {
            System.out.println(p);
            totalAge += p.ageIn(1923);
        }
        System.out.println("Average age in 1923: "
                + (double) totalAge / people.size());
        // endregion
    }
}
