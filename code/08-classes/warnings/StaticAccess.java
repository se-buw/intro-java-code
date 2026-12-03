/** Bad style: a static field accessed through an object. */
public class StaticAccess {
    public static void main(String[] args) {
        // region bad
        Student anni = new Student("Anni Albers");
        System.out.println(anni.nextNumber);     // misleading
        System.out.println(Student.nextNumber);  // clear
        // endregion
    }
}
