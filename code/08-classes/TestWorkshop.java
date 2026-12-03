// @run
/** Creates the weaving workshop and uses its fields and methods. */
public class TestWorkshop {
    public static void main(String[] args) {
        // region use
        Workshop weaving = new Workshop("Weaving",
                "Gunta Stölzl", 12);
        System.out.println(weaving.name + ": "
                + weaving.master);
        System.out.println("10 fit? " + weaving.fits(10));
        System.out.println("14 fit? " + weaving.fits(14));
        weaving.addPlaces(2);
        System.out.println("14 fit? " + weaving.fits(14));
        // endregion
    }
}
