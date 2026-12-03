// @run
/** Two workshops: every object has its own fields. */
public class TwoWorkshops {
    public static void main(String[] args) {
        // region quiz
        Workshop weaving = new Workshop("Weaving",
                "Gunta Stölzl", 12);
        Workshop pottery = new Workshop("Pottery");
        pottery.addPlaces(6);
        System.out.println(weaving.places);
        System.out.println(pottery.places);
        System.out.println(pottery.fits(10));
        // endregion
    }
}
