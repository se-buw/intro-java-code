/** An armchair is furniture is an exhibit: three classes, four constructors in a chain. */
// region chair
public class Armchair extends Furniture {
    public Armchair() {
        this("Marcel Breuer");
        System.out.println("Armchair()");
    }

    public Armchair(String designer) {
        super("steel tube");
        System.out.println(designer);
    }
}
// endregion

// region furniture
class Furniture extends Exhibit {
    public Furniture(String kind) {
        System.out.println(kind);
    }
}
// endregion

// region exhibit
class Exhibit {
    public Exhibit() {
        System.out.println("Exhibit");
    }
}
// endregion
