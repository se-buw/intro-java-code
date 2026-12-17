/** A device that is switched on when created and off when closed. */
public class Device implements AutoCloseable {
    private final String name;

    public Device(String name) {
        this.name = name;
        System.out.println(name + " on");
    }

    @Override
    public void close() {
        System.out.println(name + " off");
    }
}
