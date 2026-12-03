// @run
/** Is a record always immutable? */
public class ShallowRecord {
    public static void main(String[] args) {
        // region quiz
        Result anni = new Result("Anni Albers",
                new int[] {2, 3, 1});
        anni.grades()[1] = 1;
        System.out.println(anni.grades()[1]);
        // endregion
    }
}
