// @run
/** Comparing persons and students with == and equals. */
public class EqualsDemo {
    public static void main(String[] args) {
        // region main
        Person p1 = new Person("Josef Albers", 1888);
        Person p2 = new Person("Josef Albers", 1888);
        System.out.println(p1 == p2);
        System.out.println(p1.equals(p2));

        Student s1 = new Student("Max Bill", 1908, 2705);
        Student s2 = new Student("Max Bill", 1908, 2705);
        System.out.println(s1 == s2);
        System.out.println(s1.equals(s2));
        // endregion
    }
}
