// @run
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** Loads the saved cloakroom with try-with-resources; the file does not exist. */
public class LoadCloakroom {
    public static void main(String[] args) {
        // region main
        try (BufferedReader reader =
                 Files.newBufferedReader(Path.of("cloakroom.txt"))) {
            System.out.println(reader.readLine());
        } catch (IOException ex) {
            System.out.println("Cannot load the cloakroom: " + ex);
        }
        // endregion
    }
}
