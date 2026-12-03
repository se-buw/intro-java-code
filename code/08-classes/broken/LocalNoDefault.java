/** A local variable must be assigned on every path before it is read. */
public class LocalNoDefault {
    public static void main(String[] args) {
        int places;
        if (args.length > 0) {
            places = 12;
        }
        System.out.println(places);
    }
}
