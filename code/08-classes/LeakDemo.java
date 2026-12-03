// @run
import java.util.Arrays;

/** Changes a Transcript that has no setter methods. */
public class LeakDemo {
    public static void main(String[] args) {
        // region leak
        Transcript anni = new Transcript("Anni Albers",
                new int[] {2, 3, 1});
        System.out.println(Arrays.toString(anni.getGrades()));

        int[] grades = anni.getGrades();
        grades[1] = 1;
        System.out.println(Arrays.toString(anni.getGrades()));
        // endregion
    }
}
