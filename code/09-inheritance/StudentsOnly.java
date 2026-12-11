// @run
import java.util.ArrayList;

/** Keeps only the students of a list of persons: an ArrayList shrinks and grows. */
public class StudentsOnly {
    public static void main(String[] args) {
        // region main
        Person[] people = {
                new Student("Anni Albers", 1899, 2201),
                new Lecturer("Paul Klee", 1879, "bookbinding"),
                new Lecturer("Johannes Itten", 1888, "Vorkurs"),
                new Student("Gunta Stölzl", 1897, 1942),
                new Person("Josef Albers", 1888)};
        ArrayList<Person> students = new ArrayList<>();
        for (Person p : people) {
            students.add(p);
        }
        for (int i = students.size() - 1; i >= 0; i--) { // backwards
            if (!(students.get(i) instanceof Student)) {
                students.remove(i);
            }
        }
        students.add(0, new Student("Marcel Breuer", 1902, 2017));
        for (Person p : students) {
            System.out.println(p.getName());
        }
        // endregion
    }
}
