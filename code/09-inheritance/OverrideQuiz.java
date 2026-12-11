// @run
/** Overriding or overloading: which greet method runs? */
public class OverrideQuiz {
    public static void main(String[] args) {
        // region main
        Student anni = new Student("Anni Albers",
                1899, 2201);
        Person p = anni;
        Person paul = new Lecturer("Paul Klee", 1879,
                "bookbinding");
        Person gunta = new Student("Gunta Stölzl",
                1897, 1942);
        Student marcel = new Student("Marcel Breuer",
                1902, 2017);
        paul.greet(anni);
        gunta.greet(anni);
        marcel.greet(anni);
        marcel.greet(p);
        // endregion
    }
}
