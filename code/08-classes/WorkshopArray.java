// @run
/** Creates the elements of an array of workshops and finds the first one that fits. */
public class WorkshopArray {
    public static void main(String[] args) {
        // region array
        String[] names = {"Pottery", "Metal", "Weaving"};
        String[] masters = {"Gerhard Marcks",
                "Marianne Brandt", "Gunta Stölzl"};
        int[] places = {6, 8, 12};  // ascending
        Workshop[] workshops = new Workshop[names.length];
        for (int i = 0; i < workshops.length; i++) {
            workshops[i] = new Workshop(names[i],
                    masters[i], places[i]);
        }
        Workshop found = null;  // first one for 7
        for (Workshop workshop : workshops) {
            if (found == null && workshop.fits(7)) {
                found = workshop;
            }
        }
        System.out.println(found.name);
        // endregion
    }
}
