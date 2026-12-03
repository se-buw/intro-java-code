/** A static method has no object, so it cannot use instance fields. */
public class StaticContext {
    String name;

    static void printName() {
        System.out.println(name);
    }
}
