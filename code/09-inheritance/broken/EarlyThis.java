/** Code before super(...) must not use the object under construction. */
public class EarlyThis extends Person {
    public EarlyThis(String name, int birthYear) {
        System.out.println("new: " + getName());
        super(name, birthYear);
    }
}
