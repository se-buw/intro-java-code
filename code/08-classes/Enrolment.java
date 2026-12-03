// @run
/** Enrols students in two semesters: one shared counter hands out the numbers. */
public class Enrolment {
    public static void main(String[] args) {
        // region test
        Student anni = new Student("Anni Albers");
        Student marcel = new Student("Marcel Breuer");
        System.out.println(marcel.matriculationNumber
                - anni.matriculationNumber);

        Student.nextNumber = 130001;  // new semester, new range
        Student josef = new Student("Josef Albers");
        System.out.println(josef.matriculationNumber);
        System.out.println(anni.matriculationNumber);
        System.out.println(Student.isValidNumber(42));
        // endregion
    }
}
