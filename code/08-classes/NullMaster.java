// @run
// @expect-exception
/** Calls a method on a field that is still null. */
public class NullMaster {
    // region npe
    static int signWidth(Workshop w) {  // example: "Weaving: Gunta Stölzl"
        return w.name.length() + 2 + w.master.length();
    }

    public static void main(String[] args) {
        Workshop pottery = new Workshop("Pottery");
        System.out.println(signWidth(pottery));
    }
    // endregion
}
