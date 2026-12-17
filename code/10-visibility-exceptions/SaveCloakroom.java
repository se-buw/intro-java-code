// @run
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/** Saves the items of the cloakroom to a text file and reads them back. */
public class SaveCloakroom {
    public static void main(String[] args) throws IOException {
        // region files
        Path file = Path.of("cloakroom.txt");
        Files.writeString(file, "grey coat\nred scarf\n");  // replaces it
        List<String> lines = Files.readAllLines(file);
        for (String line : lines) {
            System.out.println(line);
        }
        // endregion
        Files.delete(file);  // clean up, so that LoadCloakroom still finds no file
    }
}
