// @run
/** A local variable or parameter shadows a field with the same name. */
public class Scope {
    // region scope
    int places = 12;  // field

    void show() {
        int places = 20;  // shadows the field
        System.out.println("local: " + places);
        System.out.println("field: " + this.places);
    }
    // endregion

    public static void main(String[] args) {
        new Scope().show();
    }
}
