/** After a = b, nobody references the weaving workshop any more. */
public class Garbage {
    public static void main(String[] args) {
        // region garbage
        Workshop a = new Workshop("Weaving",
                "Gunta Stölzl", 12);
        Workshop b = new Workshop("Metal",
                "Marianne Brandt", 8);
        a = b;
        // endregion
        System.out.println(a.name);
    }
}
