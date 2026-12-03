// @run
/** What a record provides: constructor, accessors, toString, equals. */
public class MasterDemo {
    public static void main(String[] args) {
        // region demo
        Master stoelzl = new Master(
                "Gunta Stölzl", "Weaving");
        System.out.println(stoelzl);
        System.out.println(stoelzl.workshop());
        Master same = new Master(
                "Gunta Stölzl", "Weaving");
        System.out.println(same.equals(stoelzl));
        System.out.println(same == stoelzl);
        // endregion
    }
}
