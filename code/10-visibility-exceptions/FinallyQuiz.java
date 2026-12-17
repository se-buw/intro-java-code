// @run
/** A return in the try block and a finally block. */
public class FinallyQuiz {
    // region method
    static int attempt() {
        try {
            System.out.println("try");
            return 1;
        } finally {
            System.out.println("finally");
        }
    }
    
    public static void main(String[] args) {
        System.out.println(attempt());
    }
    // endregion
}
