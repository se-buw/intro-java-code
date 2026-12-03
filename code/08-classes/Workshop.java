/** A workshop of the Bauhaus: its name, its master and the places for students. */
public class Workshop {
    // region head
    String name;     // fields: the state
    String master;
    int places;

    Workshop(String newName) {  // name only
        name = newName;
    }

    Workshop(String newName, String newMaster,
             int newPlaces) {
        name = newName;
        master = newMaster;
        places = newPlaces;
    }
    // endregion

    // region methods
    // methods: the behaviour
    boolean fits(int students) {
        return students <= places;
    }

    void addPlaces(int extra) {
        places = places + extra;
    }
    // endregion

    // region this
    Workshop(String name, int places) {
        this(name);            // Workshop(String)
        this.places = places;  // field = parameter
    }

    void appoint(String master) {
        this.master = master;
    }
    // endregion

    // region more
    boolean isLargerThan(Workshop other) {
        return places > other.places;  // this.places
    }

    @Override
    public String toString() {
        return name + " (" + master + ", " + places + " places)";
    }
    // endregion
}
