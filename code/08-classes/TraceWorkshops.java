/** Two reference variables and two Workshop objects (step through it in the debugger). */
public class TraceWorkshops {
    public static void main(String[] args) {
        // region trace
        Workshop weaving;       // declare
        weaving = new Workshop( // create, assign
                "Weaving", "Gunta Stölzl", 12);

        Workshop metal = new Workshop( // at once
                "Metal", "Marianne Brandt", 8);

        weaving.addPlaces(2);        // a method
        int places = weaving.places; // a field
        // endregion
        System.out.println(places + metal.places);
    }
}
