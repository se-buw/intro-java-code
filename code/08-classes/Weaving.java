// @run
/** A constructor whose parameter has the same name as the field. */
public class Weaving {
    // region quiz
    private String master;

    public Weaving(String master) {
        master = master;
    }

    public static void main(String[] args) {
        Weaving weaving = new Weaving("Gunta Stölzl");
        System.out.println(weaving.master);
    }
    // endregion
}
