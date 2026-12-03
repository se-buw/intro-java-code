// @run
/** Passing a primitive value and a reference to methods. */
public class PassWorkshop {
    // region methods
    static void increase(int places) {
        places = places + 2;
    }

    static void enlarge(Workshop workshop) {
        workshop.places = workshop.places + 2;
    }

    static void replace(Workshop workshop) {
        workshop = new Workshop("Metal",
                "Marianne Brandt", 8);
    }
    // endregion

    public static void main(String[] args) {
        // region main
        int places = 12;
        Workshop weaving = new Workshop("Weaving",
                "Gunta Stölzl", 12);
        increase(places);
        enlarge(weaving);
        replace(weaving);
        System.out.println(places);
        System.out.println(weaving.name);
        System.out.println(weaving.places);
        // endregion
    }
}
