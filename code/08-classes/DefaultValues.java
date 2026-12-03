// @run
/** Workshop(String) assigns only the name: the other fields keep their default values. */
public class DefaultValues {
    public static void main(String[] args) {
        // region main
        Workshop pottery = new Workshop("Pottery");
        System.out.println(pottery.master
                + " teaches " + pottery.places
                + " students in " + pottery.name);
        // endregion
    }
}
