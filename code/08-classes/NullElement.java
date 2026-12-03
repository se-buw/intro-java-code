// @expect-exception
import java.util.Arrays;

/** An array of objects starts with null in every element. */
public class NullElement {
    public static void main(String[] args) {
        // region null
        Workshop[] workshops = new Workshop[3];
        System.out.println(Arrays.toString(workshops));
        System.out.println(workshops[1].places);
        // endregion
    }
}
