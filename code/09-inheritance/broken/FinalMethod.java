/** Person.getName() is final: a subclass of Student cannot change the name. */
public class FinalMethod extends Student {
    public FinalMethod() {
        super("Anni Albers", 1899, 2201);
    }

    @Override
    public String getName() {
        return "A. Albers";
    }
}
