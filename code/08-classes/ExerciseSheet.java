// @run
import java.util.Arrays;
import java.util.Random;

/** Every student gets their own exercises; the seed makes the sheet reproducible. */
public class ExerciseSheet {
    // region sheet
    static String exercises(int matriculationNumber) {
        Random random = new Random(matriculationNumber);
        int[] picks = new int[4];
        for (int i = 0; i < picks.length; i++) {
            picks[i] = random.nextInt(1, 31);  // 1 to 30
        }
        return Arrays.toString(picks);
    }

    public static void main(String[] args) {
        System.out.println(exercises(120001));
        System.out.println(exercises(120002));
        System.out.println(exercises(120001));
    }
    // endregion
}
