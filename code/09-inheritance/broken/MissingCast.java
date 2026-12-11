/** Assigning a supertype reference to a subtype variable. */
public class MissingCast {
    public static void main(String[] args) {
        Person p = new Student("Anni Albers", 1899, 2201);
        Student s = p;
        System.out.println(s.getMatriculationNumber());
    }
}
