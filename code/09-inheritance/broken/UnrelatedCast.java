/** A cast between sibling classes cannot succeed. */
public class UnrelatedCast {
    public static void main(String[] args) {
        Student anni = new Student("Anni Albers", 1899, 2201);
        Lecturer l = (Lecturer) anni;
        System.out.println(l.getCourse());
    }
}
