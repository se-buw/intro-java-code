// @run
import java.time.LocalDate;

/** LocalDate objects cannot be changed. */
public class DateQuiz {
    public static void main(String[] args) {
        // region quiz
        LocalDate enrolment = LocalDate.of(2026, 10, 12);
        enrolment.plusWeeks(1);  // Anni: a week later
        System.out.println(enrolment);
        LocalDate late = enrolment.plusWeeks(1);
        System.out.println(late);
        // endregion
    }
}
