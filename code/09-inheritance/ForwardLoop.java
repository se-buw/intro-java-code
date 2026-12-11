// @run
import java.util.ArrayList;
import java.util.List;

/** The loop of StudentsOnly, run forwards: one person is never checked. */
public class ForwardLoop {
    public static void main(String[] args) {
        ArrayList<Person> students = new ArrayList<>(List.of(
                new Student("Anni Albers", 1899, 2201),
                new Lecturer("Paul Klee", 1879, "bookbinding"),
                new Lecturer("Johannes Itten", 1888, "Vorkurs"),
                new Student("Gunta Stölzl", 1897, 1942),
                new Person("Josef Albers", 1888)));
        // region loop
        for (int i = 0; i < students.size(); i++) { // forwards
            if (!(students.get(i) instanceof Student)) {
                students.remove(i);
            }
        }
        // endregion
        for (Person p : students) {
            System.out.println(p.getName());
        }
    }
}
