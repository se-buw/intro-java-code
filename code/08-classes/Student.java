/** A student; every new student gets the next matriculation number. */
public class Student {
    // region student
    static int nextNumber = 120001;  // static: one for the class

    String name;                     // one per object
    int matriculationNumber;

    Student(String newName) {
        name = newName;
        matriculationNumber = nextNumber;
        nextNumber++;
    }

    static boolean isValidNumber(int number) {
        return number >= 100000 && number <= 999999;
    }
    // endregion
}
