/** A return in finally silently discards the exception. */
public class ReturnInFinally {
    static int risky() {
        try {
            throw new IllegalStateException("lost");
        } finally {
            return 0;
        }
    }

    public static void main(String[] args) {
        System.out.println(risky());
    }
}
