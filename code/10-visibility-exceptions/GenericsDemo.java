// @run
/** A generic method: the compiler infers the type parameter from the argument. */
public class GenericsDemo {
    // region method
    static <T> void printAll(T[] items) {
        for (T item : items) {
            System.out.println(item);
        }
    }
    // endregion

    public static void main(String[] args) {
        // region main
        printAll(new String[] {"grey coat", "red scarf"});
        printAll(new Integer[] {4711, 1919});
        // endregion
    }
}
