// @run
/** Uses the constructor with this(...), appoint and the methods of the last section. */
public class AppointMaster {
    public static void main(String[] args) {
        // region test
        Workshop pottery = new Workshop("Pottery", 6);
        pottery.appoint("Gerhard Marcks");
        Workshop weaving = new Workshop("Weaving",
                "Gunta Stölzl", 12);
        System.out.println(pottery);
        System.out.println(weaving.isLargerThan(pottery));
        // endregion
    }
}
