// @run
/** Copying a primitive value vs. copying a reference. */
public class CopyReferences {
    public static void main(String[] args) {
        // region copy
        int i = 12;
        int j = i;
        j = 14;
        System.out.println("i = " + i);

        Workshop a = new Workshop("Weaving",
                "Gunta Stölzl", 12);
        Workshop b = a;
        b.places = 14;
        System.out.println("a.places = " + a.places);
        // endregion
    }
}
