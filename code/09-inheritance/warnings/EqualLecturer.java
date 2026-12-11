/** Two lecturers with the same name and course are equal, but hashCode is forgotten. */
public class EqualLecturer extends Lecturer {
    public EqualLecturer(String name, int birthYear, String course) {
        super(name, birthYear, course);
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof Lecturer l
                && getName().equals(l.getName())
                && getCourse().equals(l.getCourse());
    }
}
