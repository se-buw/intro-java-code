// @run
/** Furniture and Exhibit of Armchair.java, with the super() that the compiler inserts written out. */
public class ExplicitSuper {
    public static void main(String[] args) {
        new Furniture("steel tube");
    }

    static class Furniture extends Exhibit {
        // region furniture
        public Furniture(String kind) {
            super();
            System.out.println(kind);
        }
        // endregion
    }

    static class Exhibit {
        public Exhibit() {
            super();
            System.out.println("Exhibit");
        }
    }
}
